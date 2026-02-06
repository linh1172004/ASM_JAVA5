package poly.edu.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import poly.edu.entity.Account;
import poly.edu.repository.AccountRepository;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    AccountRepository accountRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        try {
            // 1. Tìm tài khoản trong Database
            Account account = accountRepo.findById(username).orElseThrow(() -> new UsernameNotFoundException(username + " not found!"));

            // 2. Lấy mật khẩu
            // Thêm {noop} để Spring hiểu là mật khẩu chưa mã hóa (plain text)
            String password = account.getPassword();

            // 3. Xác định quyền (SỬA LỖI TẠI ĐÂY: dùng getAdmin thay vì isAdmin)
            // Kiểm tra null để tránh lỗi nếu dữ liệu cũ chưa có giá trị
            boolean isAdmin = account.getAdmin() != null && account.getAdmin();
            String role = isAdmin ? "ADMIN" : "USER";

            // 4. Trả về User của Security
            return User.withUsername(username)
                    .password("{noop}" + password)
                    .roles(role)
                    .build();
        } catch (Exception e) {
            throw new UsernameNotFoundException(username + " not found!");
        }
    }
}