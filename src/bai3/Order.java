package bai3;
import java.util.Date;

public class Order {
    private String id;
    private String productName;
    private double total;
    private Date orderDate;

    // Constructor không tham số
    public Order() {
    }

    // Constructor đầy đủ tham số
    public Order(String id, String productName, double total, Date orderDate) {
        this.id = id;
        this.productName = productName;
        this.total = total;
        this.orderDate = orderDate;
    }

    // Getter & Setter

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }
}