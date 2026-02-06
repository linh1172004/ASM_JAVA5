package poly.edu.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import poly.edu.entity.*;
import poly.edu.repository.*;
import poly.edu.service.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired OrderRepository orderRepo;
    @Autowired OrderDetailRepository orderDetailRepo;
    @Autowired ProductRepository productRepo;
    @Autowired ShoppingCartService cartService;

    @Override
    public Order create(Order order) {
        // 1. Lưu hóa đơn tổng (Order) để có ID hóa đơn trước
        Order savedOrder = orderRepo.save(order);

        // 2. Chuẩn bị danh sách chi tiết hóa đơn
        List<OrderDetail> details = new ArrayList<>();

        for (CartItem item : cartService.getItems()) {
            OrderDetail detail = new OrderDetail();
            detail.setOrder(savedOrder);
            detail.setPrice(item.getPrice());
            detail.setQuantity(item.getQty());

            // QUAN TRỌNG: Lưu màu sắc từ Item trong giỏ vào Database
            // Đảm bảo Entity OrderDetail đã có trường String color
            detail.setColor(item.getColor());

            // Tìm sản phẩm thực tế từ DB để gán vào (Relationship)
            Product product = productRepo.findById(item.getId()).orElse(null);
            detail.setProduct(product);

            details.add(detail);
        }

        // 3. Lưu toàn bộ chi tiết sản phẩm vào DB
        orderDetailRepo.saveAll(details);

        // 4. Xóa giỏ hàng sau khi thanh toán thành công
        cartService.clear();

        return savedOrder;
    }
}