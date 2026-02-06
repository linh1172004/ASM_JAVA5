package poly.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import poly.edu.entity.Favorite;

public interface FavoriteRepository extends JpaRepository<Favorite, Integer> {

    // Kiểm tra xem User đã like sản phẩm này chưa (trả về true/false)
    boolean existsByAccount_UsernameAndProduct_Id(String username, Integer productId);

    // Lấy thông tin like để xóa (khi user bấm like lần 2 để bỏ like)
    Favorite findByAccount_UsernameAndProduct_Id(String username, Integer productId);
}