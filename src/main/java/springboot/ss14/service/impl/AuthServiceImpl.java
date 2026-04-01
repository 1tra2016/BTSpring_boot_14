package springboot.ss14.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import springboot.ss14.dto.response.JwtResponse;
import springboot.ss14.entity.Role;
import springboot.ss14.entity.RoleName;
import springboot.ss14.entity.User;
import springboot.ss14.repository.RoleRepository;
import springboot.ss14.repository.UserRepository;
import springboot.ss14.security.JwtProvider;
import springboot.ss14.service.IAuthService;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements IAuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtProvider jwtProvider;

    // ✅ REGISTER
    @Override
    public void register(String username, String password) {

        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Username already exists");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));

        Role role = roleRepository.findByRoleName(RoleName.ROLE_USER)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        user.setRoleSet(Set.of(role));

        userRepository.save(user);
    }

    // ✅ LOGIN
    @Override
    public JwtResponse login(String username, String password) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        String role = authentication.getAuthorities()
                .iterator().next().getAuthority();

        String token = jwtProvider.generateToken(username, role);


        return new JwtResponse(token, "Bearer", username);
    }
}