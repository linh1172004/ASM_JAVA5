package poly.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import poly.edu.entity.Order;
import poly.edu.entity.Product;
import poly.edu.repository.OrderRepository;
import poly.edu.repository.ProductRepository;
import poly.edu.service.MailerService; // 1. IMPORT SERVICE MAIL

import java.util.List;

@Controller
@RequestMapping("/admin/orders")
public class AdminOrderController {

    @Autowired
    OrderRepository orderRepo;

    @Autowired
    ProductRepository productRepo;

    @Autowired
    MailerService mailerService; // 2. TIÊM SERVICE ĐỂ GỬI MAIL

    // 1. Danh sách đơn hàng
    @GetMapping("")
    public String list(Model model) {
        List<Order> list = orderRepo.findAll(Sort.by(Sort.Direction.DESC, "createDate"));
        model.addAttribute("orders", list);
        return "admin/orders/index";
    }

    // 2. Chi tiết đơn hàng
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Long id, Model model) {
        Order order = orderRepo.findById(id).orElse(null);
        model.addAttribute("order", order);
        return "admin/orders/detail";
    }

    // 3. Xử lý logic chuyển trạng thái & Gửi Mail tự động
    @GetMapping("/update-status/{id}")
    public String updateStatus(@PathVariable("id") Long id,
                               @RequestParam("status") String status,
                               @RequestParam(value = "reason", required = false) String reason) {
        Order order = orderRepo.findById(id).orElse(null);

        if (order != null) {
            // --- LOGIC 1: TRỪ KHO (Giữ nguyên) ---
            if ("Chờ xác nhận".equals(order.getStatus()) && "Đang giao".equals(status)) {
                for (var detail : order.getOrderDetails()) {
                    Product p = detail.getProduct();
                    if (p.getQuantity() >= detail.getQuantity()) {
                        p.setQuantity(p.getQuantity() - detail.getQuantity());
                        productRepo.save(p);
                    } else {
                        return "redirect:/admin/orders/detail/" + id + "?error=out_of_stock";
                    }
                }
            }

            // --- LOGIC 2: XỬ LÝ HỦY ĐƠN (Nâng cấp) ---
            if ("Đã hủy".equals(status)) {
                if (reason != null && !reason.trim().isEmpty()) {
                    // 2.1. Lưu lý do vào cột riêng (Để sau này thống kê)
                    order.setCancelReason(reason);

                    // 2.2. Vẫn nối vào ghi chú cũ để dễ nhìn
                    String oldNote = order.getNote() == null ? "" : order.getNote();
                    order.setNote(oldNote + " | [Hủy bởi Admin: " + reason + "]");
                }
            }

            // --- LOGIC 3: LƯU TRẠNG THÁI ---
            order.setStatus(status);
            orderRepo.save(order);

            // --- LOGIC 4: GỬI MAIL THÔNG BÁO (MỚI) ---
            // Chỉ gửi khi trạng thái là: Đang giao, Đã giao, hoặc Đã hủy
            if ("Đang giao".equals(status) || "Đã giao".equals(status) || "Đã hủy".equals(status)) {
                try {
                    mailerService.sendOrderStatus(order, status, reason);
                    System.out.println(">> Đã gửi email thông báo trạng thái: " + status);
                } catch (Exception e) {
                    System.err.println(">> Lỗi gửi mail: " + e.getMessage());
                    // Không throw lỗi để tránh làm sập luồng chính của Admin
                }
            }
        }
        return "redirect:/admin/orders/detail/" + id;
    }
}