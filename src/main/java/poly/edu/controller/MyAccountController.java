package poly.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import poly.edu.entity.Account;
import poly.edu.repository.AccountRepository;

import java.security.Principal;

@Controller
public class MyAccountController {

    @Autowired
    AccountRepository accountRepo;

    // 1. Hiển thị trang profile
    @GetMapping("/account/profile")
    public String editProfile(Model model, Principal principal) {
        String username = principal.getName();
        Account user = accountRepo.findById(username).get();
        model.addAttribute("user", user);
        return "account/profile";
    }

    // 2. Xử lý cập nhật
    @PostMapping("/account/profile")
    public String updateProfile(Model model,
                                @ModelAttribute("user") Account updatedUser,
                                Principal principal) {
        String username = principal.getName();
        Account currentUser = accountRepo.findById(username).get();

        // Cập nhật thông tin (Chỉ cho sửa Tên, Email, Ảnh)
        currentUser.setFullname(updatedUser.getFullname());
        currentUser.setEmail(updatedUser.getEmail());
        currentUser.setPhoto(updatedUser.getPhoto());

        // Lưu vào DB
        accountRepo.save(currentUser);

        model.addAttribute("message", "Cập nhật thông tin thành công!");
        return "account/profile";
    }
}