package com.example.demo;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Demo minh họa tại sao HashMap không an toàn trong môi trường đa luồng.
 */
public class HashMapThreadSafeDemo {

    public static void main(String[] args) throws InterruptedException {
        // Giả sử chúng ta muốn thêm 1000 phần tử vào Map từ nhiều luồng
        int totalElements = 1000;
        Map<Integer, String> unsafeMap = new HashMap<>();

        // Tạo một Thread Pool với 10 luồng cùng làm việc
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        System.out.println("Bắt đầu thêm " + totalElements + " phần tử vào HashMap...");

        for (int i = 0; i < totalElements; i++) {
            final int index = i;
            executorService.execute(() -> {
                // Race condition và Data inconsistency xảy ra ở đây
                unsafeMap.put(index, "Value " + index);
            });
        }

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.MINUTES);

        // Kiểm tra kết quả
        System.out.println("Số lượng phần tử thực tế trong Map: " + unsafeMap.size());

        if (unsafeMap.size() < totalElements) {
            System.out.println("==> KẾT QUẢ: Dữ liệu đã bị mất! (Data Inconsistency)");
            System.out.println("Lý do: Các luồng đã ghi đè lên nhau hoặc lỗi khi tăng biến size.");
        } else {
            System.out.println("==> May mắn không mất dữ liệu lần này.");
        }

        System.out.println("\nLời khuyên: Sử dụng ConcurrentHashMap hoặc Collections.synchronizedMap() " +
                "nếu bạn làm việc với đa luồng.");
    }
}