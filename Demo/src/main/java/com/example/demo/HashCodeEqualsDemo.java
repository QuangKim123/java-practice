package com.example.demo;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Demo về mối quan hệ giữa hashCode và equals.
 */
public class HashCodeEqualsDemo {

    static class Account {
        private final String accountId;
        private final String owner;

        public Account(String accountId, String owner) {
            this.accountId = accountId;
            this.owner = owner;
        }

        // Nếu hai Account có cùng accountId, chúng được coi là bằng nhau về logic
        @Override
        public boolean equals(Object o) {
            if (this == o)
                return true;
            if (o == null || getClass() != o.getClass())
                return false;
            Account account = (Account) o;
            return Objects.equals(accountId, account.accountId);
        }

        // Theo hợp đồng: Vì equals chỉ dùng accountId, hashCode cũng chỉ được dùng
        // accountId
        @Override
        public int hashCode() {
            return Objects.hash(accountId);
        }

        @Override
        public String toString() {
            return "Account{id='" + accountId + "', owner='" + owner + "'}";
        }
    }

    public static void main(String[] args) {
        Account acc1 = new Account("ACC001", "Alice");
        Account acc2 = new Account("ACC001", "Bob"); // Cùng ID nhưng khác tên chủ sở hữu

        System.out.println("So sánh bằng equals(): " + acc1.equals(acc2));
        System.out.println("acc1 hashCode: " + acc1.hashCode());
        System.out.println("acc2 hashCode: " + acc2.hashCode());

        Set<Account> accountSet = new HashSet<>();
        accountSet.add(acc1);
        accountSet.add(acc2); // HashSet sẽ kiểm tra hashCode trước, sau đó là equals().

        System.out.println("\nKích thước HashSet (kỳ vọng là 1): " + accountSet.size());
        System.out.println("Danh sách Account trong Set: " + accountSet);
    }
}