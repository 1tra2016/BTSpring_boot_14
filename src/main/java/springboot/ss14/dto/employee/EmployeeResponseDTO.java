package springboot.ss14.dto.employee;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class EmployeeResponseDTO {
    private Long id;
    private String fullName;
    private String email;
    private BigDecimal salary;
    private String department;
    private String avatarUrl;
}
