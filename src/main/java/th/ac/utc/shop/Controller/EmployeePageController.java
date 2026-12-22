package th.ac.utc.shop.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import th.ac.utc.shop.service.EmployeeService;

@Controller
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeePageController {
    private final EmployeeService employeeService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("title", "รายชื่อพนักงานทั้งหมด");
        model.addAttribute("employees", employeeService.findAll());
        return "employees";
    }
}