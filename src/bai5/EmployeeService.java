package bai5;

import com.example.model.Employee;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class EmployeeService {

    public List<bai5.Employee> getAll() {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            return List.of(
                    new Employee("NV001","Nguyễn Thị Lan","Kế toán",15000000,sdf.parse("2020-03-01"),"Đang làm"),
                    new Employee("NV002","Trần Văn Hùng","Kỹ thuật",25000000,sdf.parse("2019-07-15"),"Đang làm"),
                    new Employee("NV003","Lê Minh Đức","Kinh doanh",18500000,sdf.parse("2021-11-20"),"Nghỉ phép"),
                    new Employee("NV004","Phạm Thu Hương","Kỹ thuật",22000000,sdf.parse("2022-01-05"),"Đang làm"),
                    new Employee("NV005","Hoàng Văn Nam","Kế toán",12000000,sdf.parse("2023-06-10"),"Thử việc")
            );
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public Employee findByCode(String code) {
        return getAll().stream()
                .filter(e -> e.getCode().equals(code))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("NOT_FOUND_" + code));
    }

    public double sumTechSalary() {
        return getAll().stream()
                .filter(e -> e.getDepartment().equals("Kỹ thuật"))
                .mapToDouble(Employee::getSalary)
                .sum();
    }
}