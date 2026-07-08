package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @GetMapping
    public String listProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "") String name,
            @RequestParam(required = false) Long price,
            @RequestParam(required = false) Integer categoryId,
            Model model) {
        
        PageRequest pageable = PageRequest.of(page, 5);
        
        // Xử lý chuỗi rỗng từ form tìm kiếm chuyển thành null để Query hoạt động đúng
        String searchName = name.trim().isEmpty() ? null : name;
        
        Page<Product> productPage = productRepository.searchProducts(searchName, price, categoryId, pageable);

        model.addAttribute("products", productPage);
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("name", name);
        model.addAttribute("price", price);
        model.addAttribute("categoryId", categoryId);

        return "list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryRepository.findAll());
        return "create";
    }

    @PostMapping("/create")
    public String saveProduct(@Valid @ModelAttribute("product") Product product, 
                              BindingResult bindingResult, 
                              Model model, 
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categoryRepository.findAll());
            return "create";
        }
        productRepository.save(product);
        redirectAttributes.addFlashAttribute("message", "Thêm mới sản phẩm thành công!");
        return "redirect:/products";
    }

    @PostMapping("/delete")
    public String deleteProducts(@RequestParam(value = "selectedIds", required = false) List<Integer> selectedIds, 
                                 RedirectAttributes redirectAttributes) {
        if (selectedIds != null && !selectedIds.isEmpty()) {
            productRepository.deleteAllById(selectedIds);
            redirectAttributes.addFlashAttribute("message", "Đã xóa các sản phẩm được chọn!");
        }
        return "redirect:/products";
    }
}