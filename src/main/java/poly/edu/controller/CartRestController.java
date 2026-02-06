package poly.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import poly.edu.service.ShoppingCartService;
import java.util.HashMap;
import java.util.Map;

@RestController
public class CartRestController {

    @Autowired
    ShoppingCartService cartService;

    // API thêm nhanh qua AJAX (Nếu bạn dùng nút mua nhanh ngoài trang danh sách)
    @GetMapping("/api/cart/add/{id}")
    public ResponseEntity<Integer> addCart(@PathVariable("id") Integer id,
                                           @RequestParam(value = "color", required = false) String color) {
        cartService.add(id, color);
        return ResponseEntity.ok(cartService.getCount());
    }

    // API cập nhật số lượng dùng Key định danh duy nhất (ID-Màu)
    @RequestMapping("/api/cart/update/{key}/{qty}")
    public ResponseEntity<Map<String, Object>> updateCart(@PathVariable("key") String key, @PathVariable("qty") Integer qty) {
        cartService.update(key, qty);

        Map<String, Object> response = new HashMap<>();
        response.put("amount", cartService.getAmount());
        response.put("count", cartService.getCount());
        response.put("qty", qty);
        return ResponseEntity.ok(response);
    }

    // API xóa dòng sản phẩm dựa trên Key (ID-Màu)
    @GetMapping("/api/cart/remove/{key}")
    public ResponseEntity<Double> removeCart(@PathVariable("key") String key) {
        cartService.remove(key);
        return ResponseEntity.ok(cartService.getAmount());
    }
}