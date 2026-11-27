package com.example.demo;

import com.example.demo.domain.model.Account;
import com.example.demo.domain.repository.AccountRepository;

import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // @CachePut: Luôn thực hiện method và cập nhật kết quả vào cache "accounts" với
    // key là id của account mới tạo
    @CachePut(value = "accounts", key = "#result.id")
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    // @Cacheable: Kiểm tra cache "accounts" trước. Nếu thấy id, trả về luôn. Nếu
    // không, chạy method rồi lưu vào cache.
    @Cacheable(value = "accounts", key = "#id")
    public Optional<Account> getAccount(Long id) {
        return accountRepository.findById(id);
    }
}