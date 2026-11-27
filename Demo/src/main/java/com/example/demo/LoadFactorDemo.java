package com.example.demo;

import java.util.HashMap;
import java.util.Map;

/**
 * Demo về Load Factor và cơ chế resize của HashMap.
 */
public class LoadFactorDemo {

    // Lớp mô phỏng đơn giản cơ chế resize của HashMap
    static class MySimpleHashMap<K, V> {
        private int capacity;
        private float loadFactor;
        private int threshold;
        private int size;
        private Object[] table; // Mảng lưu trữ (mô phỏng)

        // Constructor với capacity và loadFactor mặc định
        public MySimpleHashMap() {
            this(16, 0.75f); // Mặc định như HashMap của Java
        }

        public MySimpleHashMap(int initialCapacity, float loadFactor) {
            this.capacity = initialCapacity;
            this.loadFactor = loadFactor;
            this.threshold = (int) (this.capacity * this.loadFactor);
            this.size = 0;
            this.table = new Object[this.capacity];
            System.out.println("MySimpleHashMap khởi tạo với Capacity: " + this.capacity + ", Load Factor: "
                    + this.loadFactor + ", Threshold: " + this.threshold);
        }

        public void put(K key, V value) {
            System.out.println("\nThêm phần tử: " + key);
            
            // Tính toán vị trí lưu (Index) dựa trên hash code và capacity hiện tại
            int index = Math.abs(key.hashCode()) % capacity;
            System.out.println("  -> Vị trí (Index): hash(" + key + ") % " + capacity + " = " + index);

            size++; // Tăng số lượng phần tử

            System.out.println(
                    "  -> Current Size: " + size + ", Current Capacity: " + capacity + ", Current Threshold: " + threshold);

            // Kiểm tra nếu size vượt quá threshold
            if (size > threshold) {
                resize(); // Gọi hàm resize
            }
        }

        private void resize() {
            int oldCapacity = capacity;
            capacity *= 2; // Tăng gấp đôi capacity
            threshold = (int) (capacity * loadFactor); // Tính lại threshold mới
            this.table = new Object[capacity]; // Mô phỏng tạo mảng mới lớn hơn
            System.out.println("!!! RESIZING !!! Old Capacity: " + oldCapacity + ", New Capacity: " + capacity
                    + ", New Threshold: " + threshold);
            System.out.println("!!! REHASHING !!! Tính toán lại Index cho toàn bộ phần tử cũ sang mảng mới.");
        }

        public int getSize() {
            return size;
        }

        public int getCapacity() {
            return capacity;
        }
    }

    public static void main(String[] args) {
        MySimpleHashMap<String, String> myMap = new MySimpleHashMap<>(4, 0.75f); // Khởi tạo với capacity nhỏ hơn để dễ
                                                                                 // demo

        myMap.put("key1", "value1"); // size = 1, threshold = 3
        myMap.put("key2", "value2"); // size = 2, threshold = 3
        myMap.put("key3", "value3"); // size = 3, threshold = 3 -> Sẽ resize sau khi thêm phần tử này
        myMap.put("key4", "value4"); // size = 4, threshold = 6 (sau resize)
        myMap.put("key5", "value5"); // size = 5, threshold = 6
        myMap.put("key6", "value6"); // size = 6, threshold = 6 -> Sẽ resize sau khi thêm phần tử này
        myMap.put("key7", "value7"); // size = 7, threshold = 12 (sau resize)
    }
}