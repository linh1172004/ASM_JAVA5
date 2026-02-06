package poly.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import poly.edu.entity.Account;
import poly.edu.repository.AccountRepository;

@Controller
public class RegisterController {

    @Autowired
    AccountRepository accountRepo;

    // 1. Hiển thị form đăng ký
    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("account", new Account());
        return "register"; // Trả về file register.html
    }

    // 2. Xử lý khi bấm nút "Đăng ký"
    @PostMapping("/register")
    public String processRegister(@ModelAttribute("account") Account account, Model model) {
        // Kiểm tra xem Username đã tồn tại chưa
        if (accountRepo.existsById(account.getUsername())) {
            model.addAttribute("error", "Tên đăng nhập này đã có người dùng!");
            return "register";
        }

        // Thiết lập các giá trị mặc định
        account.setAdmin(false);      // Là khách hàng thường
        account.setActivated(true);   // Kích hoạt ngay
        account.setPhoto("");         // Ảnh đại diện để trống

        // Lưu vào Database
        // Lưu ý: Nếu bạn dùng mã hóa mật khẩu (BCrypt) thì cần mã hóa trước khi save
        // account.setPassword(passwordEncoder.encode(account.getPassword()));
        accountRepo.save(account);

        // Đăng ký thành công -> Chuyển hướng về trang login kèm thông báo
        model.addAttribute("message", "Đăng ký thành công! Hãy đăng nhập ngay.");
        return "forward:/login"; // forward để giữ lại thông báo trên url/model
    }
}