package bai1;

@Controller
public class WelcomeController {
    @RequestMapping("/welcome")
    public String welcome() {
        return "welcome";
    }
}