package com.example.demo.domain.repository;

import com.example.demo.domain.model.Account;
import org.springframework.stereotype.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
}