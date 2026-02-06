package poly.edu.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import poly.edu.entity.Account;
import poly.edu.repository.AccountRepository;
import poly.edu.service.ShoppingCartService;

@Component
public class GlobalInterceptor implements HandlerInterceptor {

    @Autowired
    ShoppingCartService cart;

    @Autowired
    AccountRepository accountRepo; // Inject thêm cái này để tìm User

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        // Chỉ xử lý khi có View trả về (tránh lỗi khi gọi API hoặc Redirect)
        if (modelAndView != null) {

            // 1. Gửi số lượng giỏ hàng (cartCount)
            request.setAttribute("cartCount", cart.getCount());

            // 2. Gửi thông tin User đăng nhập (myUser)
            if (request.getUserPrincipal() != null) {
                String username = request.getUserPrincipal().getName(); // Lấy username từ Spring Security
                Account user = accountRepo.findById(username).orElse(null);

                // Gửi biến "myUser" ra để HTML dùng (hiện tên, ảnh...)
                request.setAttribute("myUser", user);
            }
        }
    }
}