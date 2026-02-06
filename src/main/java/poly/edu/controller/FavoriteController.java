package poly.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import poly.edu.entity.Account;
import poly.edu.entity.Favorite;
import poly.edu.entity.Product;
import poly.edu.repository.AccountRepository;
import poly.edu.repository.FavoriteRepository;
import poly.edu.repository.ProductRepository;

import java.security.Principal;
import java.util.Date;

@Controller
public class FavoriteController {

    @Autowired FavoriteRepository favoriteRepo;
    @Autowired ProductRepository productRepo;
    @Autowired AccountRepository accountRepo;

    @GetMapping("/favorite/toggle/{productId}")
    public String toggle(@PathVariable("productId") Integer productId, Principal principal) {
        if(principal == null) return "redirect:/login";

        String username = principal.getName();

        if (favoriteRepo.existsByAccount_UsernameAndProduct_Id(username, productId)) {
            // Nếu đã like thì xóa
            Favorite fav = favoriteRepo.findByAccount_UsernameAndProduct_Id(username, productId);
            favoriteRepo.delete(fav);
        } else {
            // Chưa like thì thêm mới
            Favorite fav = new Favorite();
            Account user = accountRepo.findById(username).get();
            Product product = productRepo.findById(productId).get();

            fav.setAccount(user);
            fav.setProduct(product);
            fav.setLikeDate(new Date());

            favoriteRepo.save(fav);
        }

        return "redirect:/product/detail/" + productId;
    }
}