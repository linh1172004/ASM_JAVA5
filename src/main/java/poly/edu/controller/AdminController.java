package poly.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import poly.edu.repository.AccountRepository;
import poly.edu.repository.OrderRepository;
import poly.edu.repository.ProductRepository;
import java.util.List;

@Controller
public class AdminController {
    @Autowired ProductRepository productRepo;
    @Autowired OrderRepository orderRepo;
    @Autowired AccountRepository accountRepo;

    @RequestMapping({"/admin", "/admin/dashboard"})
    public String index(Model model) {
        // Thống kê cơ bản
        model.addAttribute("productCount", productRepo.count());
        model.addAttribute("orderCount", orderRepo.count());
        model.addAttribute("userCount", accountRepo.count());
        model.addAttribute("recentOrders", orderRepo.findTop5ByOrderByCreateDateDesc());

        // Xử lý dữ liệu biểu đồ doanh thu
        List<Object[]> revenueData = orderRepo.getRevenueByMonth();
        double[] monthlyRevenue = new double[12]; // Khởi tạo 12 tháng giá trị 0

        for (Object[] row : revenueData) {
            int month = ((Number) row[0]).intValue();
            double amount = ((Number) row[1]).doubleValue();
            if (month >= 1 && month <= 12) {
                monthlyRevenue[month - 1] = amount;
            }
        }
        model.addAttribute("revenueData", monthlyRevenue);

        return "admin/index";
    }
}