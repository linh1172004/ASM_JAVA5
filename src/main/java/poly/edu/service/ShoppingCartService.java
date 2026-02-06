package poly.edu.service;

import poly.edu.entity.CartItem;
import java.util.Collection;

public interface ShoppingCartService {
    // Phải có 2 tham số: id và color
    void add(Integer id, String color);

    // Đổi tham số thành String key để khớp với logic "ID-Mau"
    void remove(String key);
    void update(String key, int qty);

    void clear();
    Collection<CartItem> getItems();
    int getCount();
    double getAmount();
}