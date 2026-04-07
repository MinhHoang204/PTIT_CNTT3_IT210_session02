package bai5;
import com.example.service.EmployeeService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    private boolean notLogin(HttpSession session) {
        return session.getAttribute("loggedUser") == null;
    }

    @GetMapping("/employees")
    public String list(Model model, HttpSession session) {
        if (notLogin(session)) return "redirect:/login";

        model.addAttribute("employees", service.getAll());
        model.addAttribute("totalTechSalary", service.sumTechSalary());

        return "employees";
    }

    @GetMapping("/employees/{code}")
    public String detail(@PathVariable String code, Model model, HttpSession session) {
        if (notLogin(session)) return "redirect:/login";

        model.addAttribute("emp", service.findByCode(code));
        return "employee-detail";
    }
}