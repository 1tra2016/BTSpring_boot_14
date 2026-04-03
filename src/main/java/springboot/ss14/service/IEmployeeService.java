package springboot.ss14.service;

import org.springframework.data.domain.Page;
import springboot.ss14.dto.employee.EmployeeCreateDTO;
import springboot.ss14.entity.Employee;

public interface IEmployeeService {
    Employee create(EmployeeCreateDTO dto);
    Page<Employee> getPageEmployees(int page, int size, String sortBy, String direction);
}
