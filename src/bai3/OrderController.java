package bai3;

@Controller
public class OrderController {

    @GetMapping("/orders")
    public String orders(HttpSession session, HttpServletRequest request) {

        if (session.getAttribute("loggedUser") == null) {
            return "redirect:/login";
        }

        // Fake data
        List<Order> orders = new ArrayList<>();
        orders.add(new Order("OD01", "Laptop", 15000000, new Date()));
        orders.add(new Order("OD02", "Mouse", 200000, new Date()));
        orders.add(new Order("OD03", "Keyboard", 500000, new Date()));

        request.setAttribute("orders", orders);

        ServletContext application = request.getServletContext();

        synchronized (application) {
            Integer count = (Integer) application.getAttribute("totalViewCount");
            if (count == null) count = 0;
            application.setAttribute("totalViewCount", count + 1);
        }

        return "orders";
    }
}