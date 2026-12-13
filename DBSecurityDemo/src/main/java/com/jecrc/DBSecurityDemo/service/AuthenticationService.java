package com.jecrc.DBSecurityDemo.service;

import com.jecrc.DBSecurityDemo.dto.UserRegisterRequestDto;
import com.jecrc.DBSecurityDemo.dto.UserRegisterResponseDto;
import com.jecrc.DBSecurityDemo.entity.User;
import com.jecrc.DBSecurityDemo.repository.RoleRepository;
import com.jecrc.DBSecurityDemo.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthenticationService(UserRepository userRepository,
                                 PasswordEncoder passwordEncoder,
                                 RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
    }

    public UserRegisterResponseDto register(UserRegisterRequestDto request) {
        String username = request.getUsername();
        String password = request.getPassword();

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setEnabled(true);


        user.getRoles().add(
                roleRepository.findByName("ROLE_USER")
                        .get()
        );

        userRepository.save(user);

        return UserRegisterResponseDto
                .builder()
                .username(user.getUsername())
                .message("User with username " + user.getUsername() + " saved successfully.")
                .build();
    }
}
