package th.ac.utc.shop.Controller;

import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import th.ac.utc.shop.model.Product;
import th.ac.utc.shop.service.ProductService;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductPageController {
    private final ProductService productService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("title", "สินค้าทั้งหมด");
        model.addAttribute("products", productService.findAll());
        return "products";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Optional<Product> product = productService.findById(id);
        if (product.isEmpty()) {
            model.addAttribute("id", id);
            return "not-found";
        }
        model.addAttribute("product", product.get());
        return "product-detail";
    }

    @GetMapping("/search")
    public String search(@RequestParam(defaultValue = "") String keyword,
                         @RequestParam(required = false) Double maxPrice,
                         Model model) {
        model.addAttribute("title", "ผลการค้นหา: " + keyword);
        model.addAttribute("products", productService.search(keyword, maxPrice));
        model.addAttribute("keyword", keyword);
        model.addAttribute("maxPrice", maxPrice);
        return "products";
    }
}