package poly.edu.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
@Data
@Entity
@Table(name = "Favorites", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"Username", "ProductId"})
})
public class Favorite implements Serializable {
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

    @Temporal(TemporalType.DATE)
    Date likeDate = new Date();
}