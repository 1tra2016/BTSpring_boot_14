package springboot.ss14.mapper;

import org.mapstruct.Mapper;
import springboot.ss14.dto.employee.EmployeeResponseDTO;
import springboot.ss14.entity.Employee;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    EmployeeResponseDTO toResponseDTO(Employee employee);
    List<EmployeeResponseDTO> toDTOList(List<Employee> employees);
}