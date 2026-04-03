package springboot.ss14.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import springboot.ss14.dto.employee.EmployeeCreateDTO;
import springboot.ss14.dto.employee.EmployeeResponseDTO;
import springboot.ss14.dto.response.ApiResponse;
import springboot.ss14.entity.Employee;
import springboot.ss14.mapper.EmployeeMapper;
import springboot.ss14.service.IEmployeeService;

import java.util.List;
import java.util.Map;

@RequestMapping("/api/v1/employees")
@RestController
@RequiredArgsConstructor
public class EmployeeController {
    private final IEmployeeService employeeService;
    private final EmployeeMapper employeeMapper;

    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeResponseDTO>>> getEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String direction
    ) {

        Page<Employee> employeePage = employeeService.getPageEmployees(page, size, sortBy, direction);
        List<EmployeeResponseDTO> data = employeeMapper.toDTOList(employeePage.getContent());

        Map<String, Object> meta = Map.of(
                "page", employeePage.getNumber(),
                "size", employeePage.getSize(),
                "totalElements", employeePage.getTotalElements(),
                "totalPages", employeePage.getTotalPages()
        );
        return ResponseEntity.ok(ApiResponse.success(200, data, meta));
    }

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> createEmployee(
            @ModelAttribute EmployeeCreateDTO dto
    ) {
        return ResponseEntity.ok(ApiResponse.success(201,
                employeeMapper.toResponseDTO(employeeService.create(dto))
        ));
    }
}