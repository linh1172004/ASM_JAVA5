package poly.edu.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class InterceptorConfig implements WebMvcConfigurer {

    @Autowired
    GlobalInterceptor globalInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Đăng ký Interceptor để nó chạy trên mọi đường dẫn
        registry.addInterceptor(globalInterceptor)
                .addPathPatterns("/**") // Áp dụng cho tất cả
                .excludePathPatterns("/assets/**", "/css/**", "/js/**", "/images/**"); // Trừ các file tĩnh
    }
}