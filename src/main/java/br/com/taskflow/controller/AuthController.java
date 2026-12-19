package br.com.taskflow.controller;

import br.com.taskflow.entity.Usuario.UserLoginDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private final AuthenticationManager authenticationManager;

    public AuthController(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/api/login")
    public ResponseEntity<Authentication> login(@Valid @RequestBody UserLoginDTO user){
        var auth = new UsernamePasswordAuthenticationToken(user.email(), user.password());
        var response = this.authenticationManager.authenticate(auth);
        return ResponseEntity.ok(response);
    }
}
