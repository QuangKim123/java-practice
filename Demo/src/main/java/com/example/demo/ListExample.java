package com.example.demo;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListExample {
    public static void main(String[] args) {
        // 1. ArrayList: Sử dụng mảng động (Dynamic Array)
        // Phù hợp khi bạn cần truy xuất phần tử theo index thường xuyên.
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Java");
        arrayList.add("Python");
        arrayList.add("C++");

        // Fast Random Access: O(1)
        // Truy cập trực tiếp vào vùng nhớ thông qua chỉ số (index)
        System.out.println("ArrayList - Phần tử thứ 1: " + arrayList.get(1));

        // 2. LinkedList: Sử dụng danh sách liên kết kép (Doubly Linked List)
        // Phù hợp khi bạn cần thêm hoặc xóa phần tử ở đầu hoặc cuối danh sách thường
        // xuyên.
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Spring Boot");
        linkedList.add("Hibernate");

        // Fast Insert/Delete: O(1) tại đầu hoặc cuối
        // Không cần dịch chuyển (shift) các phần tử như mảng, chỉ cần đổi tham chiếu
        // (pointer)
        linkedList.addFirst("Maven");
        linkedList.addLast("Docker");

        // Slow Random Access: O(n)
        // Để lấy phần tử thứ 1, LinkedList phải duyệt từ đầu (Maven -> Spring Boot)
        System.out.println("LinkedList - Phần tử thứ 1: " + linkedList.get(1));

        System.out.println("\nCấu trúc LinkedList hiện tại: " + linkedList);
    }
}
