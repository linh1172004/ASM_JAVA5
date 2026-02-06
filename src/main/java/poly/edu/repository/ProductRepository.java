package poly.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import poly.edu.entity.Product;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    List<Product> findByCategory_Id(String cid);

    List<Product> findTop10ByOrderByIdDesc();

    // NÂNG CẤP: Tìm theo tên SP HOẶC tên danh mục
    @Query("SELECT p FROM Product p WHERE p.name LIKE %?1% OR p.category.name LIKE %?1%")
    List<Product> findByKeywords(String keywords);

    @Query("SELECT p.category.name, sum(p.quantity), sum(p.price * p.quantity), min(p.price), max(p.price), avg(p.price) " +
            "FROM Product p GROUP BY p.category.name")
    List<Object[]> getInventoryStats();
}