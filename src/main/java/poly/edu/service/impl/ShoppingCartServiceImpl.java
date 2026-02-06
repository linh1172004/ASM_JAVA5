package poly.edu.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;
import poly.edu.entity.CartItem;
import poly.edu.entity.Product;
import poly.edu.repository.ProductRepository;
import poly.edu.service.ShoppingCartService;
import java.util.*;

@Service
@SessionScope
public class ShoppingCartServiceImpl implements ShoppingCartService {
    @Autowired ProductRepository productRepo;

    // Key bây giờ là String (Ví dụ: "42-Titan")
    Map<String, CartItem> maps = new HashMap<>();

    @Override
    public void add(Integer id, String color) {
        String key = id + (color != null && !color.isEmpty() ? "-" + color : "");
        CartItem item = maps.get(key);
        if (item == null) {
            Product p = productRepo.findById(id).orElse(null);
            if (p == null) return;
            item = new CartItem(p.getId(), p.getName(), p.getPrice(), p.getImage(), color, 1);
            maps.put(key, item);
        } else {
            item.setQty(item.getQty() + 1);
        }
    }

    @Override
    public void remove(String key) { maps.remove(key); }

    @Override
    public void update(String key, int qty) {
        CartItem item = maps.get(key);
        if(item != null) item.setQty(qty);
    }

    @Override
    public void clear() { maps.clear(); }
    @Override
    public Collection<CartItem> getItems() { return maps.values(); }
    @Override
    public int getCount() { return maps.values().stream().mapToInt(i -> i.getQty()).sum(); }
    @Override
    public double getAmount() { return maps.values().stream().mapToDouble(i -> i.getPrice() * i.getQty()).sum(); }
}