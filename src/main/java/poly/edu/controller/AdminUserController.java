package poly.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import poly.edu.entity.Account;
import poly.edu.entity.Order;
import poly.edu.repository.AccountRepository;
import poly.edu.repository.OrderRepository;

import java.util.List;

@Controller
@RequestMapping("/admin/users")
public class AdminUserController {

    @Autowired AccountRepository accountRepo;
    @Autowired OrderRepository orderRepo; // Inject thêm repository đơn hàng

    @GetMapping("")
    public String index(Model model) {
        model.addAttribute("users", accountRepo.findAll());
        return "admin/users/index";
    }

    // MỚI: Xem danh sách đơn hàng và thống kê tiền của 1 User
    @GetMapping("/orders/{username}")
    public String viewUserOrders(@PathVariable("username") String username, Model model) {
        Account user = accountRepo.findById(username).orElse(null);
        List<Order> orders = orderRepo.findByUsername(username);
        Double totalSpent = orderRepo.getTotalSpentByUserThisMonth(username);

        model.addAttribute("user", user);
        model.addAttribute("orders", orders);
        model.addAttribute("totalSpent", totalSpent != null ? totalSpent : 0.0);
        return "admin/users/user_orders";
    }

    @GetMapping("/edit/{username}")
    public String edit(@PathVariable("username") String username, Model model) {
        Account user = accountRepo.findById(username).orElse(null);
        model.addAttribute("user", user);
        return "admin/users/form";
    }

    @PostMapping("/update")
    public String update(Account account) {
        Account current = accountRepo.findById(account.getUsername()).get();
        account.setPassword(current.getPassword());
        accountRepo.save(account);
        return "redirect:/admin/users";
    }

    @GetMapping("/delete/{username}")
    public String delete(@PathVariable("username") String username) {
        try {
            accountRepo.deleteById(username);
        } catch (Exception e) {
            return "redirect:/admin/users?error=delete_failed";
        }
        return "redirect:/admin/users";
    }
}