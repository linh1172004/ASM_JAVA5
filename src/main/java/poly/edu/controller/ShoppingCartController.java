package poly.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import poly.edu.service.ShoppingCartService;

@Controller
public class ShoppingCartController {
    @Autowired ShoppingCartService cartService;

    @GetMapping("/cart/view")
    public String view(Model model) {
        model.addAttribute("cart", cartService.getItems());
        model.addAttribute("amount", cartService.getAmount());
        return "cart";
    }

    // Cập nhật hàm Add để nhận màu từ URL (?color=...)
    @GetMapping("/cart/add/{id}")
    public String add(@PathVariable("id") Integer id,
                      @RequestParam(value = "color", required = false) String color) {
        cartService.add(id, color);
        return "redirect:/cart/view";
    }

    // Xóa dòng sản phẩm dựa trên Key (ID-Màu)
    @GetMapping("/cart/remove/{key}")
    public String remove(@PathVariable("key") String key) {
        cartService.remove(key);
        return "redirect:/cart/view";
    }

    @RequestMapping("/cart/update/{key}/{qty}")
    public String update(@PathVariable("key") String key, @PathVariable("qty") Integer qty) {
        cartService.update(key, qty);
        return "redirect:/cart/view";
    }

    @RequestMapping("/cart/clear")
    public String clear() {
        cartService.clear();
        return "redirect:/cart/view";
    }
}