package poly.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import poly.edu.repository.ProductRepository;
import poly.edu.service.ShoppingCartService; // 1. IMPORT THÊM SERVICE

@Controller
public class HomeController {
    @Autowired
    ProductRepository productRepo;

    @Autowired
    ShoppingCartService cartService; // 2. TIÊM SERVICE GIỎ HÀNG VÀO

    @RequestMapping({"/", "/home/index"})
    public String index(Model model) {
        // --- PHẦN CŨ (GIỮ NGUYÊN KHÔNG XÓA) ---
        // 1. Sản phẩm mới nhất (Cho Flash Sale)
        model.addAttribute("items", productRepo.findTop10ByOrderByIdDesc());

        // 2. Lấy dữ liệu từng danh mục
        model.addAttribute("phones", productRepo.findByCategory_Id("1000"));      // Điện thoại
        model.addAttribute("laptops", productRepo.findByCategory_Id("1001"));     // Laptop
        model.addAttribute("tablets", productRepo.findByCategory_Id("1002"));     // Tablet
        model.addAttribute("watches", productRepo.findByCategory_Id("1003"));     // Đồng hồ
        model.addAttribute("audios", productRepo.findByCategory_Id("1004"));      // Âm thanh
        model.addAttribute("smarthomes", productRepo.findByCategory_Id("1005"));  // Smart Home
        model.addAttribute("accessories", productRepo.findByCategory_Id("1006")); // Phụ kiện
        model.addAttribute("gaming", productRepo.findByCategory_Id("1007"));      // Gaming Gear
        model.addAttribute("sims", productRepo.findByCategory_Id("1008"));        // Sim & Thẻ

        // --- PHẦN CẬP NHẬT MỚI (ĐỂ ICON GIỎ HÀNG KHÔNG BỊ VỀ 0) ---
        model.addAttribute("cartCount", cartService.getCount());

        return "home";
    }
}