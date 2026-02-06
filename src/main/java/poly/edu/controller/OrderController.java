package poly.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import poly.edu.entity.Account;
import poly.edu.entity.Order;
import poly.edu.repository.AccountRepository;
import poly.edu.repository.OrderRepository;
import poly.edu.service.OrderService;
import poly.edu.service.ShoppingCartService;

import java.util.Date;
import java.util.List;

@Controller
public class OrderController {

    @Autowired ShoppingCartService cartService;
    @Autowired OrderService orderService;
    @Autowired AccountRepository accountRepo;
    @Autowired OrderRepository orderRepo;

    // 1. Trang thanh toán
    @RequestMapping("/order/checkout")
    public String checkout(Model model) {
        // Nếu giỏ trống thì đá về trang chủ
        if (cartService.getCount() == 0) return "redirect:/";

        // Lấy thông tin user đang đăng nhập
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Account user = accountRepo.findById(username).orElse(null);

        // Gửi dữ liệu sang view
        model.addAttribute("cart", cartService.getItems());
        model.addAttribute("amount", cartService.getAmount());
        model.addAttribute("user", user);

        return "checkout";
    }

    // 2. Thực hiện đặt hàng
    @PostMapping("/order/purchase")
    public String purchase(Order order) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Account account = accountRepo.findById(username).orElse(null);

        order.setCreateDate(new Date());
        order.setAccount(account);

        Order savedOrder = orderService.create(order);

        // Đặt xong chuyển hướng ngay sang trang chi tiết đơn hàng đó
        return "redirect:/order/detail/" + savedOrder.getId();
    }

    // 3. Danh sách đơn hàng (QUAN TRỌNG: Sửa lỗi 404 ở đây)
    @RequestMapping("/order/list")
    public String list(Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        // Gọi hàm tìm kiếm trong Repo (Bạn nhớ phải có hàm findByUsername trong OrderRepository nhé)
        List<Order> list = orderRepo.findByUsername(username);
        model.addAttribute("orders", list);
        return "order/list";
    }

    // 4. Chi tiết đơn hàng
    @RequestMapping("/order/detail/{id}")
    public String detail(@PathVariable("id") Long id, Model model) {
        Order order = orderRepo.findById(id).orElse(null);
        model.addAttribute("order", order);
        return "order/detail";
    }
}   