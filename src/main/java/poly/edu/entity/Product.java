package poly.edu.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

@SuppressWarnings("serial")
@Data
@Entity
@Table(name = "Products")
public class Product implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;

    String name;
    String image;
    Double price;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    String description;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    String specifications;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    String colors;

    @Temporal(TemporalType.DATE)
    @Column(name = "CreateDate")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    Date createDate = new Date();

    Boolean available;

    @Column(name = "Quantity")
    Integer quantity = 0;

    @ManyToOne
    @JoinColumn(name = "CategoryId")
    Category category;

    // --- QUAN TRỌNG NHẤT: PHẢI CÓ FetchType.EAGER ---
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    List<ProductImage> productImages;

    @JsonIgnore
    @OneToMany(mappedBy = "product")
    List<Review> reviews;

    @JsonIgnore
    @OneToMany(mappedBy = "product")
    List<OrderDetail> orderDetails;
}