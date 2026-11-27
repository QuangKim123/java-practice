package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

/**
 * 1. Định nghĩa Interface để trừu tượng hóa hành vi.
 */
interface MessageService {
    void sendMessage(String msg);
}

/**
 * 2. Các Implementation cụ thể được đánh dấu là @Component hoặc @Service.
 * Spring IoC Container sẽ tự động phát hiện và quản lý các class này (Bean).
 */
@Service
class EmailServiceImpl implements MessageService {
    @Override
    public void sendMessage(String msg) {
        System.out.println("Email sent: " + msg);
    }
}

@Service
class SmsServiceImpl implements MessageService {
    @Override
    public void sendMessage(String msg) {
        System.out.println("SMS sent: " + msg);
    }
}

/**
 * 3. Dependency Injection: NotificationClient không tự tạo MessageService.
 * Nó yêu cầu một MessageService thông qua Constructor.
 */
@Component
class NotificationClient {
    private final MessageService messageService;

    // Constructor Injection (Khuyến khích dùng cách này)
    // Spring sẽ tự tìm Bean MessageService để "inject" vào đây.
    public NotificationClient(MessageService messageService) {
        this.messageService = messageService;
    }

    public void processMessage(String msg) {
        this.messageService.sendMessage(msg);
    }
}