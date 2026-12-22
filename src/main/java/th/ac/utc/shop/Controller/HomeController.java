package th.ac.utc.shop.Controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import th.ac.utc.shop.service.ProductService;
@Controller
public class HomeController {
    private final ProductService productService;
    private final String shopName;
    public HomeController(ProductService productService,
                          @Value("${shop.name}") String shopName) {
        this.productService = productService;
        this.shopName = shopName;
    }
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("shopName", shopName);
        model.addAttribute("productCount", productService.findAll().size());
        model.addAttribute("products", productService.findAll().stream().limit(3).toList());
        return "home"; // → templates/home.html
    }
}