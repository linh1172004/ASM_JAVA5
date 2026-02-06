package poly.edu.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;
import java.util.List;

@SuppressWarnings("serial")
@Data
@Entity
@Table(name = "Accounts")
public class Account implements Serializable {
    @Id
    @Column(columnDefinition = "varchar(50)") // Ép cứng độ dài 50
    String username;

    String password;
    String fullname;
    String email;
    String photo;

    Boolean admin = false;
    Boolean activated = true;

    @OneToMany(mappedBy = "account")
    List<Order> orders;
}