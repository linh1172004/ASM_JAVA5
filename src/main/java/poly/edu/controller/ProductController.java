package poly.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import poly.edu.entity.Product;
import poly.edu.entity.Review;
import poly.edu.repository.FavoriteRepository;
import poly.edu.repository.ProductRepository;
import poly.edu.repository.ReviewRepository;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

@Controller
public class ProductController {

    @Autowired
    ProductRepository productRepo;

    @Autowired
    ReviewRepository reviewRepo;    // Cần thêm cái này để lấy đánh giá

    @Autowired
    FavoriteRepository favoriteRepo; // Cần thêm cái này để check Yêu thích

    // 1. Hiển thị danh sách sản phẩm (Có hỗ trợ lọc theo loại hàng cid)
    @RequestMapping("/product/list")
    public String list(Model model, @RequestParam(value = "cid", required = false) String cid) {
        if (cid != null) {
            List<Product> list = productRepo.findByCategory_Id(cid);
            model.addAttribute("items", list);
        } else {
            List<Product> list = productRepo.findAll();
            model.addAttribute("items", list);
        }
        return "product/list";
    }

    // 2. CHI TIẾT SẢN PHẨM (Đã nâng cấp Review & Favorite)
    @GetMapping("/product/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id, Principal principal) {
        // A. Lấy thông tin sản phẩm
        Product item = productRepo.findById(id).orElse(null);
        model.addAttribute("item", item);

        if (item != null) {
            // B. Lấy danh sách đánh giá (Review) từ Database
            List<Review> reviews = reviewRepo.findByProduct_Id(id);
            model.addAttribute("reviews", reviews);

            // C. Lấy sản phẩm cùng loại (Gợi ý)
            List<Product> relatedProducts = productRepo.findByCategory_Id(item.getCategory().getId());
            relatedProducts.removeIf(p -> p.getId().equals(item.getId())); // Loại bỏ chính nó
            model.addAttribute("related", relatedProducts);

            // D. Kiểm tra User đã Yêu thích sản phẩm này chưa?
            boolean isFavorite = false;
            if (principal != null) { // Nếu đã đăng nhập
                String username = principal.getName();
                // Kiểm tra trong bảng Favorite
                isFavorite = favoriteRepo.existsByAccount_UsernameAndProduct_Id(username, id);
            }
            model.addAttribute("isFavorite", isFavorite);
        }

        return "product/detail";
    }

    // 3. Tìm kiếm sản phẩm (Dùng Query Database thay vì lọc Stream để nhanh hơn)
    @RequestMapping("/product/search")
    public String search(Model model, @RequestParam("keywords") Optional<String> kw) {
        String keywords = kw.orElse("");

        // Gọi hàm tìm kiếm theo tên (Bạn cần đảm bảo ProductRepository đã có hàm này)
        List<Product> list = productRepo.findByKeywords(keywords);

        model.addAttribute("items", list);
        model.addAttribute("keywords", keywords);
        return "product/list";
    }
}