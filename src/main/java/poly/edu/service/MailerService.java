package poly.edu.service;

import poly.edu.entity.Order;

public interface MailerService {
    // Hàm gửi email chung
    void send(String to, String subject, String body);

    // Hàm chuyên dụng để gửi thông báo đơn hàng
    void sendOrderStatus(Order order, String status, String reason);
}