package springboot.ss14.dto.user;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
}
