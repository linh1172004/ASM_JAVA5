package poly.edu.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Product_Images")
public class ProductImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    String url;

    @ManyToOne
    @JoinColumn(name = "ProductId")
    Product product; // <--- TÊN BIẾN NÀY PHẢI LÀ 'product'
}