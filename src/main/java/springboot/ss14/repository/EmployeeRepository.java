package springboot.ss14.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import springboot.ss14.entity.Employee;
import springboot.ss14.entity.Role;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
