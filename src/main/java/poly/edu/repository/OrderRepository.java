package poly.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import poly.edu.entity.Order;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    @Query("SELECT o FROM Order o WHERE o.account.username = ?1")
    List<Order> findByUsername(String username);

    List<Order> findTop5ByOrderByCreateDateDesc();

    @Query(value = "SELECT MONTH(o.CreateDate) as Month, SUM(d.Price * d.Quantity) as Revenue " +
            "FROM OrderDetails d JOIN Orders o ON d.OrderId = o.Id " +
            "WHERE YEAR(o.CreateDate) = YEAR(GETDATE()) AND o.Status = N'Đã giao' " +
            "GROUP BY MONTH(o.CreateDate)", nativeQuery = true)
    List<Object[]> getRevenueByMonth();

    // MỚI: Tính tổng tiền một User đã mua trong tháng hiện tại (Chỉ tính đơn 'Đã giao')
    @Query(value = "SELECT SUM(d.Price * d.Quantity) FROM OrderDetails d " +
            "JOIN Orders o ON d.OrderId = o.Id " +
            "WHERE o.Username = ?1 AND o.Status = N'Đã giao' " +
            "AND MONTH(o.CreateDate) = MONTH(GETDATE()) " +
            "AND YEAR(o.CreateDate) = YEAR(GETDATE())", nativeQuery = true)
    Double getTotalSpentByUserThisMonth(String username);
}