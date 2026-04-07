package bai5;

import java.util.Date;
public class Employee {
    private String code;
    private String name;
    private String department;
    private double salary;
    private Date joinDate;
    private String status;

    public Employee() {}

    public Employee(String code, String name, String department, double salary, Date joinDate, String status) {
        this.code = code;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.joinDate = joinDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }
}