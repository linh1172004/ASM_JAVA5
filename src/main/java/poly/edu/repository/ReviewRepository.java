package poly.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import poly.edu.entity.Review;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Tìm đánh giá theo Product ID và sắp xếp ngày tạo mới nhất lên đầu
    // Lưu ý: Dùng r.product.id thay vì findByProductId để tránh lỗi mapping
    @Query("SELECT r FROM Review r WHERE r.product.id = ?1 ORDER BY r.createDate DESC")
    List<Review> findByProduct_Id(Integer productId);
}