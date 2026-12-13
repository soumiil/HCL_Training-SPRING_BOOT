package com.jecrc.DBSecurityDemo.controller;

import com.jecrc.DBSecurityDemo.dto.UserRegisterRequestDto;
import com.jecrc.DBSecurityDemo.dto.UserRegisterResponseDto;
import com.jecrc.DBSecurityDemo.service.AuthenticationService;
import lombok.Getter;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final AuthenticationService authenticationService;

    public UserController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @GetMapping("/hello")
    public String sayHello(Authentication auth) {
        return "Hello you are logged in as " + auth.getName();
    }

    // Register
    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(@RequestBody UserRegisterRequestDto request) {
        UserRegisterResponseDto registeredUser = authenticationService.register(request);
        return ResponseEntity.ok(registeredUser);
    }

    // CSRF TOKEN
//    @GetMapping("/token")
//    public CsrfToken getToken(CsrfToken csrfToken) {
//        return csrfToken;
//    }
}
