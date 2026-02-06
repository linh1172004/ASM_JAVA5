package poly.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import poly.edu.entity.Product;
import poly.edu.entity.ProductImage;
import poly.edu.repository.CategoryRepository;
import poly.edu.repository.ProductImageRepository;
import poly.edu.repository.ProductRepository;

import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/admin/products")
public class AdminProductController {

    @Autowired ProductRepository productRepo;
    @Autowired CategoryRepository categoryRepo;
    @Autowired ProductImageRepository productImageRepo;

    @GetMapping("")
    public String index(Model model) {
        model.addAttribute("items", productRepo.findAll());
        return "admin/products/index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryRepo.findAll());
        return "admin/products/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, Model model) {
        Product p = productRepo.findById(id).orElse(null);
        model.addAttribute("product", p);
        model.addAttribute("categories", categoryRepo.findAll());
        return "admin/products/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("product") Product product,
                       @RequestParam(value = "more_images", required = false) List<String> moreImages) {

        if(product.getId() == null) {
            product.setCreateDate(new Date());
        }

        // 1. Lưu sản phẩm chính
        Product savedProduct = productRepo.save(product);

        // 2. Lưu danh sách ảnh phụ
        if (moreImages != null) {
            // Xóa ảnh cũ để cập nhật lại list mới
            if (product.getId() != null) {
                try { productImageRepo.deleteByProductId(savedProduct.getId()); } catch (Exception e) {}
            }

            for (String url : moreImages) {
                if (url != null && !url.trim().isEmpty()) {
                    ProductImage img = new ProductImage();
                    img.setProduct(savedProduct);
                    img.setUrl(url.trim());
                    productImageRepo.save(img);
                }
            }
        }
        return "redirect:/admin/products";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        productImageRepo.deleteByProductId(id);
        productRepo.deleteById(id);
        return "redirect:/admin/products";
    }
}