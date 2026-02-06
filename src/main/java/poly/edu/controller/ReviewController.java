package poly.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import poly.edu.entity.Review;
import poly.edu.repository.AccountRepository;
import poly.edu.repository.ProductRepository;
import poly.edu.repository.ReviewRepository;

import java.security.Principal;
import java.util.Date;

@Controller
public class ReviewController {

    @Autowired ReviewRepository reviewRepo;
    @Autowired ProductRepository productRepo;
    @Autowired AccountRepository accountRepo;

    @PostMapping("/review/add")
    public String add(@RequestParam("productId") Integer productId,
                      @RequestParam("rating") Integer rating,
                      @RequestParam("comment") String comment,
                      Principal principal) {
        if(principal == null) return "redirect:/login";

        Review review = new Review();
        review.setAccount(accountRepo.findById(principal.getName()).get());
        review.setProduct(productRepo.findById(productId).get());
        review.setRating(rating);
        review.setComment(comment);

        // SỬA LỖI Ở ĐÂY: Trong Entity tên là createDate thì setter là setCreateDate
        review.setCreateDate(new Date());

        reviewRepo.save(review);

        return "redirect:/product/detail/" + productId;
    }
}