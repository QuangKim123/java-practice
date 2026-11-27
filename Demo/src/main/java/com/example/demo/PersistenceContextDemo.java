package com.example.demo;

import com.example.demo.domain.model.Account;
import com.example.demo.domain.repository.AccountRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@Service
public class PersistenceContextDemo {

    @PersistenceContext
    private EntityManager em;

    private final AccountRepository accountRepository;

    public PersistenceContextDemo(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional(isolation = Isolation.REPEATABLE_READ, propagation = Propagation.REQUIRED)
    public void demonstratePersistenceContext() {

        // ===== 1. persist() — entity becomes MANAGED =====
        Account account = new Account();
        account.setAccountHolder("Alice");
        account.setBalance(BigDecimal.valueOf(1000.0));

        em.persist(account); // INSERT is queued, entity is now managed
        System.out.println("After persist, ID assigned: " + account.getId());

        // ===== 2. Identity guarantee (first-level cache) =====
        Account fetched1 = em.find(Account.class, account.getId());
        Account fetched2 = em.find(Account.class, account.getId()); // no second SQL query

        System.out.println("Same reference? " + (fetched1 == fetched2)); // true

        // ===== 3. Dirty checking — no explicit save needed =====
        account.setBalance(BigDecimal.valueOf(2000.0)); // change is tracked automatically
        // At flush/commit time, Hibernate issues UPDATE without em.merge()

        // ===== 4. detach() — entity leaves the persistence context =====
        em.detach(account);
        account.setBalance(BigDecimal.valueOf(9999.0)); // this change is NOT tracked anymore

        // ===== 5. merge() — re-attach a detached entity =====
        Account merged = em.merge(account); // returns a NEW managed copy
        System.out.println("Same as original? " + (merged == account)); // false
        // merged is managed, account is still detached

        // ===== 6. flush() — force SQL to execute NOW =====
        merged.setAccountHolder("Alice Updated");
        em.flush(); // UPDATE executes immediately, without waiting for commit

        // ===== 7. clear() — evict ALL entities from the context =====
        em.clear();
        Account freshFetch = em.find(Account.class, merged.getId()); // hits DB again
        System.out.println("After clear, same ref? " + (freshFetch == merged)); // false
    }
}
