package poly.edu.service.impl;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import poly.edu.service.MailerService;
import poly.edu.entity.Order;

@Service
public class MailerServiceImpl implements MailerService {

    @Autowired
    JavaMailSender mailer;

    @Override
    @Async // Chạy ngầm để không làm Admin phải chờ load trang
    public void send(String to, String subject, String body) {
        try {
            MimeMessage message = mailer.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "utf-8");

            helper.setFrom("PolyShop <support@polyshop.edu.vn>");
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body, true); // true = cho phép HTML

            mailer.send(message);
            System.out.println("Đã gửi mail thành công cho: " + to);
        } catch (MessagingException e) {
            e.printStackTrace();
            System.out.println("Lỗi gửi mail: " + e.getMessage());
        }
    }

    @Override
    public void sendOrderStatus(Order order, String status, String reason) {
        String subject = "";
        String body = "";
        String fullname = order.getAccount().getFullname();

        // Template Email đẹp mắt (Sử dụng HTML/CSS Inline)
        String templateHead = "<html><body><div style='font-family: Arial, sans-serif; max-width: 600px; margin: 0 auto; padding: 20px; border: 1px solid #eee; border-radius: 10px;'>";
        String templateLogo = "<div style='text-align: center; background: #00483d; padding: 15px; border-radius: 10px 10px 0 0;'><h2 style='color: #fff; margin: 0;'>POLYSHOP</h2></div>";
        String templateFooter = "<hr style='border: 0; border-top: 1px solid #eee; margin: 20px 0;'><p style='font-size: 12px; color: #888; text-align: center;'>Đây là email tự động, vui lòng không trả lời.</p></div></body></html>";

        if (status.equals("Đang giao")) {
            subject = "🚚 Đơn hàng #" + order.getId() + " đang được giao!";
            body = templateHead + templateLogo +
                    "<div style='padding: 20px;'>" +
                    "<p>Xin chào <b>" + fullname + "</b>,</p>" +
                    "<p>Đơn hàng <b>#" + order.getId() + "</b> của bạn đã được đóng gói và bàn giao cho đơn vị vận chuyển.</p>" +
                    "<p style='color: #00483d; font-weight: bold;'>Vui lòng chú ý điện thoại để nhận hàng nhé!</p>" +
                    "<a href='http://localhost:8080/order/detail/" + order.getId() + "' style='display: inline-block; padding: 10px 20px; background: #00483d; color: #fff; text-decoration: none; border-radius: 5px; margin-top: 10px;'>Xem chi tiết đơn hàng</a>" +
                    "</div>" + templateFooter;

        } else if (status.equals("Đã giao")) {
            subject = "✅ Giao hàng thành công đơn #" + order.getId();
            body = templateHead + templateLogo +
                    "<div style='padding: 20px;'>" +
                    "<p>Xin chào <b>" + fullname + "</b>,</p>" +
                    "<p>Cảm ơn bạn đã mua sắm tại PolyShop. Đơn hàng <b>#" + order.getId() + "</b> đã được giao thành công.</p>" +
                    "<p>Hãy dành chút thời gian đánh giá sản phẩm để nhận xu tích lũy nhé!</p>" +
                    "</div>" + templateFooter;

        } else if (status.equals("Đã hủy")) {
            subject = "❌ Thông báo hủy đơn hàng #" + order.getId();
            body = templateHead + templateLogo +
                    "<div style='padding: 20px;'>" +
                    "<p>Xin chào <b>" + fullname + "</b>,</p>" +
                    "<p>Rất tiếc, đơn hàng <b>#" + order.getId() + "</b> của bạn đã bị hủy.</p>" +
                    "<div style='background: #ffebee; color: #c62828; padding: 10px; border-radius: 5px; margin: 10px 0;'>" +
                    "<b>Lý do hủy:</b> " + (reason != null ? reason : "Không xác định") +
                    "</div>" +
                    "<p>Nếu có thắc mắc, vui lòng liên hệ tổng đài 1900.xxxx.</p>" +
                    "</div>" + templateFooter;
        }

        // Gọi hàm gửi
        this.send(order.getAccount().getEmail(), subject, body);
    }
}