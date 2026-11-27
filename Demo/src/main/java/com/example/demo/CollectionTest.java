package com.example.demo;

import java.util.*;

/**
 * A simple demonstration of the differences between List, Set, and Map.
 */
public class CollectionTest {

    public static void main(String[] args) {
        // 1. List (ArrayList): Maintains insertion order and allows duplicates.
        // Good for: Transaction history, audit logs.
        List<String> accountList = new ArrayList<>();
        accountList.add("ACC101");
        accountList.add("ACC102");
        accountList.add("ACC101"); // Duplicate

        System.out.println("--- List (ArrayList) ---");
        System.out.println("Maintains order and allows duplicates: " + accountList);

        // 2. Set (HashSet): Does NOT allow duplicates and does NOT guarantee order.
        // Good for: Unique IDs, supported currency codes (USD, EUR, etc).
        Set<String> accountSet = new HashSet<>();
        accountSet.add("ACC101");
        accountSet.add("ACC102");
        accountSet.add("ACC101"); // This duplicate will be ignored

        System.out.println("\n--- Set (HashSet) ---");
        System.out.println("No duplicates allowed: " + accountSet);

        // 3. Map (HashMap): Key-Value pairs. Keys must be unique.
        // Good for: Looking up an Account object by its ID String.
        Map<String, Double> accountBalances = new HashMap<>();
        accountBalances.put("ACC101", 1500.00);
        accountBalances.put("ACC102", 2500.50);
        accountBalances.put("ACC101", 1800.00); // Overwrites the value for the existing key "ACC101"

        System.out.println("\n--- Map (HashMap) ---");
        System.out.println("Key-Value pairs (ACC101 overwritten): " + accountBalances);
        System.out.println("Balance for ACC102: $" + accountBalances.get("ACC102"));

        // 4. Hash Collision Demo
        // A collision occurs when two DIFFERENT keys produce the same hashCode.
        // In Java, the strings "Aa" and "BB" both have a hashCode of 2112.
        String key1 = "Aa";
        String key2 = "BB";

        System.out.println("\n--- Hash Collision Demo ---");
        System.out.println("HashCode for '" + key1 + "': " + key1.hashCode());
        System.out.println("HashCode for '" + key2 + "': " + key2.hashCode());

        Map<String, String> collisionMap = new HashMap<>();
        collisionMap.put(key1, "First Account Data");
        collisionMap.put(key2, "Second Account Data");

        // Even though they share the same hash bucket, HashMap uses .equals() to find
        // the right one.
        System.out.println("Map content despite collision: " + collisionMap);
        System.out.println("Retrieve '" + key1 + "': " + collisionMap.get(key1));
    }
}