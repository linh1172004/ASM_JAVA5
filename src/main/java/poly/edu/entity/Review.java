package poly.edu.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;

@Data
@Entity
@Table(name = "Reviews")
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne
    // QUAN TRỌNG: Thêm columnDefinition để khớp với bảng Account
    @JoinColumn(name = "Username", columnDefinition = "varchar(50)")
    Account account;

    @ManyToOne
    @JoinColumn(name = "ProductId")
    Product product;

    Integer rating; // 1 đến 5 sao
    String comment;

    @Temporal(TemporalType.TIMESTAMP)
    Date createDate = new Date();
}