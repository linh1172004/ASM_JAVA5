package poly.edu.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;
import java.util.List;

@SuppressWarnings("serial")
@Data
@Entity
@Table(name = "Orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String address;

    @Column(name = "Phone")
    String phone;

    @Temporal(TemporalType.DATE)
    @Column(name = "CreateDate")
    Date createDate = new Date();

    @ManyToOne
    @JoinColumn(name = "Username", columnDefinition = "varchar(50)")
    Account account;

    @OneToMany(mappedBy = "order")
    List<OrderDetail> orderDetails;

    @Column(name = "Status")
    String status = "Chờ xác nhận";

    @Column(name = "Note")
    String note; // Ghi chú của khách

    @Column(name = "Cancel_Reason", columnDefinition = "NVARCHAR(MAX)")
    String cancelReason; // Lý do hủy của Admin
}