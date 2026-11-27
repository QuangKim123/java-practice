package com.example.demo;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Demo minh họa chi tiết thuộc tính Isolation (Cô lập) trong ACID của Database Transactions.
 * Demo sử dụng H2 In-Memory Database cùng với CountDownLatch để điều phối thứ tự chạy
 * của 2 transaction đồng thời (concurrent transactions) nhằm tái hiện các hiện tượng:
 * 1. Dirty Read (Đọc rác) & cách giải quyết bằng READ_COMMITTED
 * 2. Non-repeatable Read (Đọc không lặp lại) & cách giải quyết bằng REPEATABLE_READ
 * 3. Lost Update (Mất cập nhật) & cách giải quyết bằng Pessimistic Locking (SELECT FOR UPDATE)
 */
public class AcidIsolationDemo {

    private static final String JDBC_URL = "jdbc:h2:mem:acid_demo;DB_CLOSE_DELAY=-1";
    private static final String DB_USER = "sa";
    private static final String DB_PASSWORD = "";

    // Mã màu ANSI để in console bắt mắt hơn
    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String YELLOW = "\u001B[33m";
    private static final String CYAN = "\u001B[36m";
    private static final String PURPLE = "\u001B[35m";
    private static final String BLUE = "\u001B[34m";

    public static void main(String[] args) {
        System.out.println(CYAN + "==========================================================================" + RESET);
        System.out.println(CYAN + "     ACID TRANSACTION ISOLATION DEMO (H2 IN-MEMORY DATABASE)" + RESET);
        System.out.println(CYAN + "==========================================================================" + RESET);

        try {
            // Khởi tạo bảng dữ liệu mẫu
            initDatabaseSchema();

            // Chạy từng Scenario demo
            demoScenario1_DirtyRead();
            demoScenario2_NonRepeatableRead();
            demoScenario3_LostUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void initDatabaseSchema() throws SQLException {
        try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);
             Statement stmt = conn.createStatement()) {
            
            stmt.execute("DROP TABLE IF EXISTS ACCOUNTS");
            stmt.execute("CREATE TABLE ACCOUNTS (" +
                    "id INT PRIMARY KEY, " +
                    "account_holder VARCHAR(255), " +
                    "balance DECIMAL(19, 4)" +
                    ")");
            
            System.out.println(GREEN + "[Database] Đã tạo bảng ACCOUNTS thành công!" + RESET);
        }
    }

    private static void resetAccountBalance(double balance) throws SQLException {
        try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(
                     "MERGE INTO ACCOUNTS (id, account_holder, balance) KEY(id) VALUES (1, 'Alice', ?)")) {
            pstmt.setBigDecimal(1, BigDecimal.valueOf(balance));
            pstmt.executeUpdate();
        }
    }

    private static BigDecimal getAccountBalanceDirectly() throws SQLException {
        try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT balance FROM ACCOUNTS WHERE id = 1")) {
            if (rs.next()) {
                return rs.getBigDecimal("balance");
            }
            return BigDecimal.ZERO;
        }
    }

    // ==========================================================================
    // SCENARIO 1: DIRTY READ (ĐỌC RÁC)
    // ==========================================================================
    private static void demoScenario1_DirtyRead() throws Exception {
        System.out.println("\n" + PURPLE + "--------------------------------------------------------------------------" + RESET);
        System.out.println(PURPLE + "SCENARIO 1: DIRTY READ DEMO (ĐỌC DỮ LIỆU CHƯA COMMIT)" + RESET);
        System.out.println(PURPLE + "--------------------------------------------------------------------------" + RESET);

        // ----------------- TEST 1.1: Sử dụng READ_UNCOMMITTED (Sẽ bị lỗi Dirty Read) -----------------
        System.out.println(YELLOW + "\n>>> TEST 1.1: Sử dụng READ_UNCOMMITTED (Cho phép đọc chưa commit)" + RESET);
        resetAccountBalance(1000.0);
        runDirtyReadSimulation(Connection.TRANSACTION_READ_UNCOMMITTED);

        // ----------------- TEST 1.2: Sử dụng READ_COMMITTED (Giải quyết được Dirty Read) -----------------
        System.out.println(YELLOW + "\n>>> TEST 1.2: Sử dụng READ_COMMITTED (Chỉ đọc dữ liệu đã commit)" + RESET);
        resetAccountBalance(1000.0);
        runDirtyReadSimulation(Connection.TRANSACTION_READ_COMMITTED);
    }

    private static void runDirtyReadSimulation(int isolationLevel) throws Exception {
        CountDownLatch latch1 = new CountDownLatch(1); // T1 báo đã update, T2 có thể đọc
        CountDownLatch latch2 = new CountDownLatch(1); // T2 báo đã đọc xong, T1 có thể rollback

        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Transaction 1 (Thread 1): Người rút/chuyển tiền nhưng bị lỗi dẫn đến Rollback
        executor.submit(() -> {
            try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD)) {
                conn.setAutoCommit(false); // Bắt đầu Transaction 1
                System.out.println(BLUE + "[Tx 1] Bắt đầu transaction. Số dư ban đầu: $1,000." + RESET);

                // T1 cập nhật số dư lên $1,500 nhưng chưa COMMIT
                try (PreparedStatement pstmt = conn.prepareStatement(
                        "UPDATE ACCOUNTS SET balance = ? WHERE id = 1")) {
                    pstmt.setBigDecimal(1, BigDecimal.valueOf(1500.0));
                    pstmt.executeUpdate();
                }
                System.out.println(BLUE + "[Tx 1] Đã tạm cập nhật số dư lên $1,500 (CHƯA COMMIT)." + RESET);

                // Báo cho Thread 2 biết là đã cập nhật xong để Thread 2 vào đọc dữ liệu
                latch1.countDown();

                // Đợi Thread 2 đọc xong dữ liệu rác rồi mới rollback
                latch2.await();

                System.out.println(BLUE + "[Tx 1] Xảy ra lỗi hệ thống! Thực hiện ROLLBACK..." + RESET);
                conn.rollback();
                System.out.println(BLUE + "[Tx 1] Đã rollback thành công. Kết thúc Tx 1." + RESET);

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // Transaction 2 (Thread 2): Người truy vấn số dư
        executor.submit(() -> {
            try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD)) {
                conn.setTransactionIsolation(isolationLevel);
                conn.setAutoCommit(false); // Bắt đầu Transaction 2

                // Đợi Thread 1 cập nhật xong số dư lên $1,500
                latch1.await();

                System.out.println(GREEN + "[Tx 2] Bắt đầu transaction truy vấn..." + RESET);
                BigDecimal balanceRead = BigDecimal.ZERO;
                try (Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery("SELECT balance FROM ACCOUNTS WHERE id = 1")) {
                    if (rs.next()) {
                        balanceRead = rs.getBigDecimal("balance");
                    }
                }

                System.out.println(GREEN + "[Tx 2] Kết quả đọc được: $" + balanceRead + RESET);
                conn.commit(); // Kết thúc Tx 2

                // Báo cho Thread 1 biết là đã đọc xong, Thread 1 có thể tiến hành rollback
                latch2.countDown();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("\n[Kết quả cuối cùng] Số dư thực tế trong DB: $" + getAccountBalanceDirectly());
        BigDecimal finalBal = getAccountBalanceDirectly();
        if (finalBal.doubleValue() == 1000.0) {
            System.out.println(GREEN + "==> NHẬN XÉT: Cơ sở dữ liệu nhất quán. Không có dữ liệu ảo." + RESET);
        } else {
            System.out.println(RED + "==> NHẬN XÉT: Lỗi bảo toàn dữ liệu nghiêm trọng!" + RESET);
        }
    }


    // ==========================================================================
    // SCENARIO 2: NON-REPEATABLE READ (ĐỌC KHÔNG LẶP LẠI)
    // ==========================================================================
    private static void demoScenario2_NonRepeatableRead() throws Exception {
        System.out.println("\n" + PURPLE + "--------------------------------------------------------------------------" + RESET);
        System.out.println(PURPLE + "SCENARIO 2: NON-REPEATABLE READ DEMO (DỮ LIỆU THAY ĐỔI GIỮA TRANSACTION)" + RESET);
        System.out.println(PURPLE + "--------------------------------------------------------------------------" + RESET);

        // ----------------- TEST 2.1: Sử dụng READ_COMMITTED (Bị lỗi Non-Repeatable Read) -----------------
        System.out.println(YELLOW + "\n>>> TEST 2.1: Sử dụng READ_COMMITTED (Dữ liệu bị thay đổi trong transaction)" + RESET);
        resetAccountBalance(1000.0);
        runNonRepeatableReadSimulation(Connection.TRANSACTION_READ_COMMITTED);

        // ----------------- TEST 2.2: Sử dụng REPEATABLE_READ (Giải quyết được Non-Repeatable Read) -----------------
        System.out.println(YELLOW + "\n>>> TEST 2.2: Sử dụng REPEATABLE_READ (Dữ liệu không thay đổi trong transaction)" + RESET);
        resetAccountBalance(1000.0);
        runNonRepeatableReadSimulation(Connection.TRANSACTION_REPEATABLE_READ);
    }

    private static void runNonRepeatableReadSimulation(int isolationLevel) throws Exception {
        CountDownLatch latch1 = new CountDownLatch(1); // T1 đọc lần 1 xong, báo T2 update
        CountDownLatch latch2 = new CountDownLatch(1); // T2 update + commit xong, báo T1 đọc lần 2

        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Transaction 1 (Thread 1): Đọc báo cáo số dư 2 lần trong cùng 1 transaction
        executor.submit(() -> {
            try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD)) {
                conn.setTransactionIsolation(isolationLevel);
                conn.setAutoCommit(false); // Bắt đầu Transaction 1

                // Đọc lần 1
                BigDecimal balance1 = BigDecimal.ZERO;
                try (Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery("SELECT balance FROM ACCOUNTS WHERE id = 1")) {
                    if (rs.next()) {
                        balance1 = rs.getBigDecimal("balance");
                    }
                }
                System.out.println(BLUE + "[Tx 1] Đọc lần 1: $" + balance1 + RESET);

                // Báo cho Thread 2 vào cập nhật và commit dữ liệu
                latch1.countDown();

                // Đợi Thread 2 commit xong dữ liệu mới
                latch2.await();

                // Đọc lần 2 trong cùng một transaction
                BigDecimal balance2 = BigDecimal.ZERO;
                try (Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery("SELECT balance FROM ACCOUNTS WHERE id = 1")) {
                    if (rs.next()) {
                        balance2 = rs.getBigDecimal("balance");
                    }
                }
                System.out.println(BLUE + "[Tx 1] Đọc lần 2: $" + balance2 + RESET);

                if (balance1.compareTo(balance2) == 0) {
                    System.out.println(GREEN + "[Tx 1] KẾT QUẢ: Đọc lặp lại thành công! Số dư nhất quán." + RESET);
                } else {
                    System.out.println(RED + "[Tx 1] KẾT QUẢ: Non-Repeatable Read xảy ra! Số dư thay đổi từ $" 
                            + balance1 + " thành $" + balance2 + RESET);
                }

                conn.commit(); // Kết thúc Tx 1

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // Transaction 2 (Thread 2): Cập nhật số dư ở giữa quá trình của Tx 1
        executor.submit(() -> {
            try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD)) {
                conn.setAutoCommit(false); // Bắt đầu Transaction 2

                // Đợi Thread 1 đọc xong lần 1
                latch1.await();

                System.out.println(GREEN + "[Tx 2] Cập nhật số dư Alice thành $1,200 và COMMIT ngay lập tức..." + RESET);
                try (PreparedStatement pstmt = conn.prepareStatement(
                        "UPDATE ACCOUNTS SET balance = ? WHERE id = 1")) {
                    pstmt.setBigDecimal(1, BigDecimal.valueOf(1200.0));
                    pstmt.executeUpdate();
                }
                conn.commit(); // Commit thành công!
                System.out.println(GREEN + "[Tx 2] Đã commit thành công!" + RESET);

                // Báo cho Thread 1 vào đọc lần 2
                latch2.countDown();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);
    }


    // ==========================================================================
    // SCENARIO 3: LOST UPDATE (MẤT CẬP NHẬT)
    // ==========================================================================
    private static void demoScenario2_LostUpdate() {
        // Hàm chuyển hướng gọi demoScenario3_LostUpdate
    }

    private static void demoScenario3_LostUpdate() throws Exception {
        System.out.println("\n" + PURPLE + "--------------------------------------------------------------------------" + RESET);
        System.out.println(PURPLE + "SCENARIO 3: LOST UPDATE DEMO (RACE CONDITION GHI ĐÈ LÊN NHAU)" + RESET);
        System.out.println(PURPLE + "--------------------------------------------------------------------------" + RESET);

        // ----------------- TEST 3.1: Sử dụng READ_COMMITTED thông thường (Bị Lost Update) -----------------
        System.out.println(YELLOW + "\n>>> TEST 3.1: Sử dụng READ_COMMITTED thông thường (Mất cập nhật)" + RESET);
        resetAccountBalance(1000.0);
        runLostUpdateSimulation(false);

        // ----------------- TEST 3.2: Sử dụng SELECT FOR UPDATE (Pessimistic Locking - Giải quyết Lost Update) -----------------
        System.out.println(YELLOW + "\n>>> TEST 3.2: Sử dụng PESSIMISTIC LOCKING (SELECT ... FOR UPDATE - Khóa dòng)" + RESET);
        resetAccountBalance(1000.0);
        runLostUpdateSimulation(true);
    }

    private static void runLostUpdateSimulation(boolean usePessimisticLock) throws Exception {
        // Sử dụng latch để đảm bảo cả 2 transaction đều đọc cùng một thời điểm $1,000
        CountDownLatch readLatch = new CountDownLatch(1);
        CountDownLatch writeLatch = new CountDownLatch(1);

        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Transaction 1 (Thread 1): Cộng $100 vào tài khoản
        executor.submit(() -> {
            try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD)) {
                conn.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
                conn.setAutoCommit(false);

                // Đọc số dư hiện tại
                BigDecimal balance = BigDecimal.ZERO;
                String query = usePessimisticLock 
                        ? "SELECT balance FROM ACCOUNTS WHERE id = 1 FOR UPDATE" 
                        : "SELECT balance FROM ACCOUNTS WHERE id = 1";
                
                System.out.println(BLUE + "[Tx 1] Đang đọc số dư..." + RESET);
                try (Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery(query)) {
                    if (rs.next()) {
                        balance = rs.getBigDecimal("balance");
                    }
                }
                System.out.println(BLUE + "[Tx 1] Đọc được số dư: $" + balance + RESET);

                // Đảm bảo cả hai đều đọc xong giá trị cũ trước khi tiến hành cập nhật
                readLatch.countDown();

                // Chờ đợi 200ms giả lập tính toán logic kinh doanh phức tạp
                Thread.sleep(200);

                BigDecimal newBalance = balance.add(BigDecimal.valueOf(100.0));
                System.out.println(BLUE + "[Tx 1] Tính toán số dư mới: $" + balance + " + $100 = $" + newBalance + RESET);

                try (PreparedStatement pstmt = conn.prepareStatement(
                        "UPDATE ACCOUNTS SET balance = ? WHERE id = 1")) {
                    pstmt.setBigDecimal(1, newBalance);
                    pstmt.executeUpdate();
                }
                System.out.println(BLUE + "[Tx 1] Đã ghi đè số dư lên $" + newBalance + " và COMMIT." + RESET);
                conn.commit();

                writeLatch.countDown();

            } catch (Exception e) {
                System.out.println(RED + "[Tx 1] LỖI HOẶC BỊ LOCK: " + e.getMessage() + RESET);
            }
        });

        // Transaction 2 (Thread 2): Cộng $200 vào tài khoản đồng thời
        executor.submit(() -> {
            try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD)) {
                conn.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
                conn.setAutoCommit(false);

                // Đợi Tx 1 bắt đầu đọc để đảm bảo chạy đồng thời
                Thread.sleep(50); 

                BigDecimal balance = BigDecimal.ZERO;
                String query = usePessimisticLock 
                        ? "SELECT balance FROM ACCOUNTS WHERE id = 1 FOR UPDATE" 
                        : "SELECT balance FROM ACCOUNTS WHERE id = 1";

                System.out.println(GREEN + "[Tx 2] Đang đọc số dư..." + (usePessimisticLock ? " (Sẽ bị block nếu dùng Khóa dòng)" : "") + RESET);
                try (Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery(query)) {
                    if (rs.next()) {
                        balance = rs.getBigDecimal("balance");
                    }
                }
                System.out.println(GREEN + "[Tx 2] Đọc được số dư: $" + balance + RESET);

                // Đợi Tx 1 đọc xong nếu chạy ở chế độ không khóa
                readLatch.await();

                // Chờ đợi 100ms giả lập xử lý
                Thread.sleep(100);

                BigDecimal newBalance = balance.add(BigDecimal.valueOf(200.0));
                System.out.println(GREEN + "[Tx 2] Tính toán số dư mới: $" + balance + " + $200 = $" + newBalance + RESET);

                try (PreparedStatement pstmt = conn.prepareStatement(
                        "UPDATE ACCOUNTS SET balance = ? WHERE id = 1")) {
                    pstmt.setBigDecimal(1, newBalance);
                    pstmt.executeUpdate();
                }
                System.out.println(GREEN + "[Tx 2] Đã ghi đè số dư lên $" + newBalance + " và COMMIT." + RESET);
                conn.commit();

            } catch (Exception e) {
                System.out.println(RED + "[Tx 2] LỖI HOẶC BỊ LOCK: " + e.getMessage() + RESET);
            }
        });

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("\n[Kết quả cuối cùng] Số dư thực tế trong DB: $" + getAccountBalanceDirectly());
        BigDecimal finalBal = getAccountBalanceDirectly();
        if (finalBal.doubleValue() == 1300.0) {
            System.out.println(GREEN + "==> NHẬN XÉT: Thành công! Số dư hoàn toàn chính xác ($1,000 + $100 + $200 = $1,300)." + RESET);
        } else {
            System.out.println(RED + "==> NHẬN XÉT: THẤT BẠI! Mất cập nhật (Lost Update) đã xảy ra. Số dư chỉ là $" + finalBal + RESET);
        }
    }
}
