package br.com.taskflow.controller;

import br.com.taskflow.entity.Usuario.User;
import br.com.taskflow.entity.Usuario.UserRegisterDTO;
import br.com.taskflow.entity.Usuario.UserViewDTO;
import br.com.taskflow.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UserViewDTO> register(@RequestBody @Valid UserRegisterDTO user){
        var response = this.service.register(user);

        URI location = URI.create("/api/user/" + response.id());

        return ResponseEntity.created(location).body(response);
    }
}
