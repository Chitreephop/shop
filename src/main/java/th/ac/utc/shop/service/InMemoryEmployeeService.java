package th.ac.utc.shop.service;

import org.springframework.stereotype.Service;
import th.ac.utc.shop.model.Employee;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class InMemoryEmployeeService implements EmployeeService {
    private final List<Employee> employees = new ArrayList<>();
    private long nextId = 1;


    public InMemoryEmployeeService() {
        System.out.println(">>> InMemoryProductService created: " + this.hashCode());
        save(new Employee(null, "สมชาย ใจดี", "ผู้จัดการ", 45000.0));
        save(new Employee(null, "สมหญิง รักงาน", "พนักงานขาย", 25000.0));
        save(new Employee(null, "สมศักดิ์ ขยันยิ่ง", "บัญชี", 30000.0));
    }

    @Override
    public List<Employee> findAll() {
        return employees;
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return employees.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }

    @Override
    public Employee save(Employee employee) {
        if (employee.getId() == null) {
            employee.setId(nextId++);
            employees.add(employee);
        } else {
            deleteById(employee.getId());
            employees.add(employee);
        }
        return employee;
    }

    @Override
    public void deleteById(Long id) {
        employees.removeIf(e -> e.getId().equals(id));
    }
}