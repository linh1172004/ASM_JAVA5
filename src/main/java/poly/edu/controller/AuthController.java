package poly.edu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String formLogin() {
        return "login"; // Trả về file login.html (Giao diện đăng nhập đẹp mình gửi lúc nãy)
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "error/403"; // Bạn cần tạo file 403.html báo lỗi "Không có quyền"
    }
}