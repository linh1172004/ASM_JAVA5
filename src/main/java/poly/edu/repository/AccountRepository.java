package poly.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import poly.edu.entity.Account;

public interface AccountRepository extends JpaRepository<Account, String> {
    // Hàm này giúp tìm tài khoản theo Username
}