package poly.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import poly.edu.repository.ProductRepository;

import java.util.List;

@Controller
@RequestMapping("/admin/reports")
public class AdminReportController {

    @Autowired
    ProductRepository productRepo;

    @GetMapping("/inventory")
    public String inventory(Model model) {
        List<Object[]> items = productRepo.getInventoryStats();
        model.addAttribute("items", items);
        return "admin/reports/inventory";
    }
}