package springboot.ss14.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/employees")
@RestController
public class EmployeeController {

    @GetMapping
    public String getAll() {
        return "Danh sách nhân viên";
    }
}