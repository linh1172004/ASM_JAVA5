package poly.edu.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    Integer id;
    String name;
    double price;
    String image;
    String color;
    int qty = 1;

    // Trả về Key duy nhất cho dòng sản phẩm (Ví dụ: "10-Đỏ", "10-Xanh")
    public String getCartKey() {
        return id + (color != null && !color.isEmpty() ? "-" + color : "");
    }
}