package springboot.ss14.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import springboot.ss14.dto.employee.EmployeeCreateDTO;
import springboot.ss14.entity.Employee;
import springboot.ss14.repository.EmployeeRepository;
import springboot.ss14.service.ICloudinaryService;
import springboot.ss14.service.IEmployeeService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements IEmployeeService {
    private final EmployeeRepository employeeRepository;
    private final ICloudinaryService cloudinaryService;

    @Override
    public Employee create(EmployeeCreateDTO dto) {

        String avatarUrl = cloudinaryService.uploadFile(dto.getAvatarFile());

        Employee employee = new Employee();
        employee.setFullName(dto.getFullName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setAvatarUrl(avatarUrl);

        return employeeRepository.save(employee);
    }

    @Override
    public Page<Employee> getPageEmployees(int page, int size, String sortBy, String direction) {
        List<String> allowedSortFields = List.of("id", "fullName", "email", "department", "salary");

        if (!allowedSortFields.contains(sortBy)) {
            sortBy = "id";
        }

        Sort.Direction dir = direction.equalsIgnoreCase("desc")
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(page, size, Sort.by(dir, sortBy));
        return employeeRepository.findAll(pageable);
    }

}
