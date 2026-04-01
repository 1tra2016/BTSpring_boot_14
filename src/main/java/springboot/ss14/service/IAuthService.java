package springboot.ss14.service;

import springboot.ss14.dto.response.JwtResponse;

public interface IAuthService {
    void register(String username, String password);
    JwtResponse login(String username, String password);
}
