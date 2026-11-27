package com.example.demo;

/**
 * Demo so sánh giữa Inheritance (Kế thừa) và Composition (Thành phần).
 */
public class CompositionDemo {

    // --- CÁCH 1: INHERITANCE (Tạo ra hierarchy phức tạp và cứng nhắc) ---
    // Nếu ta muốn một Robot vừa biết Bay vừa biết Lau nhà, ta phải tạo class
    // FlyingCleaningRobot.
    // Nếu thêm kỹ năng Bơi, số lượng class sẽ bùng nổ (Combinatorial Explosion).
    static class Robot {
        void work() {
            System.out.println("Robot đang hoạt động...");
        }
    }

    static class CleaningRobot extends Robot {
        @Override
        void work() {
            System.out.println("Đang lau nhà...");
        }
    }

    // --- CÁCH 2: COMPOSITION (Linh hoạt và giảm coupling) ---

    // Định nghĩa các hành vi (Behavior) độc lập
    interface Skill {
        void execute();
    }

    static class CleaningSkill implements Skill {
        public void execute() {
            System.out.println("Hành vi: Đang lau sàn sạch bóng.");
        }
    }

    static class FlyingSkill implements Skill {
        public void execute() {
            System.out.println("Hành vi: Đang bay trên không trung.");
        }
    }

    static class BarkingSkill implements Skill {
        public void execute() {
            System.out.println("Hành vi: Gâu gâu! (Cảnh báo trộm)");
        }
    }

    // Lớp SmartRobot sử dụng Composition
    static class SmartRobot {
        private Skill currentSkill;

        // Linh hoạt behavior runtime: Có thể thay đổi kỹ năng bất cứ lúc nào
        public void setSkill(Skill skill) {
            this.currentSkill = skill;
        }

        public void performTask() {
            if (currentSkill != null) {
                currentSkill.execute();
            } else {
                System.out.println("Robot chưa được cài đặt kỹ năng.");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Demo Composition over Inheritance ===");

        // 1. Khởi tạo một Robot đa năng
        SmartRobot myRobot = new SmartRobot();

        // 2. Gán kỹ năng lau nhà
        myRobot.setSkill(new CleaningSkill());
        myRobot.performTask();

        // 3. Linh hoạt behavior runtime: Đổi sang kỹ năng bay mà không cần tạo object mới
        System.out.println("\n--- Thay đổi kỹ năng tại Runtime ---");
        myRobot.setSkill(new FlyingSkill());
        myRobot.performTask();

        // 4. Thêm kỹ năng mới (Barking) cực kỳ dễ dàng mà không làm hỏng cấu trúc cũ
        myRobot.setSkill(new BarkingSkill());
        myRobot.performTask();
    }
}
