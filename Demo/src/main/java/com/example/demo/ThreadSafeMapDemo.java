package com.example.demo;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Demo so sánh ConcurrentHashMap và Collections.synchronizedMap.
 */
public class ThreadSafeMapDemo {

    public static void main(String[] args) throws InterruptedException {
        int totalElements = 10000000;

        // Cách 1: ConcurrentHashMap
        // Cơ chế: Lock-free (CAS) hoặc bucket-level locking.
        // Hiệu năng: Rất cao khi có nhiều luồng.
        System.out.println("--- Đang kiểm tra ConcurrentHashMap ---");
        testMapStability(new ConcurrentHashMap<>(), totalElements);

        // Cách 2: Collections.synchronizedMap
        // Cơ chế: Khóa toàn bộ object (Object-level locking).
        // Hiệu năng: Thấp hơn vì các luồng phải xếp hàng chờ nhau.
        System.out.println("\n--- Đang kiểm tra Collections.synchronizedMap ---");
        testMapStability(Collections.synchronizedMap(new HashMap<>()), totalElements);
    }

    /**
     * Phương thức thực hiện thêm dữ liệu từ nhiều luồng để kiểm tra tính toàn vẹn.
     */
    private static void testMapStability(Map<Integer, String> map, int totalElements) throws InterruptedException {
        // Sử dụng 20 luồng cùng làm việc để tạo áp lực
        ExecutorService executorService = Executors.newFixedThreadPool(20);

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < totalElements; i++) {
            final int index = i;
            executorService.execute(() -> {
                map.put(index, "Value " + index);
            });
        }

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.MINUTES);

        long endTime = System.currentTimeMillis();

        System.out.println("Kích thước thực tế trong Map: " + map.size());
        System.out.println("Thời gian hoàn thành: " + (endTime - startTime) + "ms");

        if (map.size() == totalElements) {
            System.out.println("==> KẾT QUẢ: Thành công! Dữ liệu được bảo toàn đầy đủ.");
        } else {
            System.out.println("==> KẾT QUẢ: Thất bại! Vẫn xảy ra mất dữ liệu.");
        }
    }
}