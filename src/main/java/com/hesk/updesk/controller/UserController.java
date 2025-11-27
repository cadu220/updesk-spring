package com.hesk.updesk.controller;


import com.hesk.updesk.dtos.LoginDTO;
import com.hesk.updesk.dtos.LoginRequestDTO;
import com.hesk.updesk.dtos.UserRequestDTO;
import com.hesk.updesk.dtos.UserResponseDTO;
import com.hesk.updesk.models.User;
import com.hesk.updesk.service.TokenService;
import com.hesk.updesk.service.UserService;
import jakarta.validation.Valid;
import jdk.jfr.Description;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserService userService;

    @Autowired
    private TokenService tokenService;

    @PostMapping("/register")
    @Description("Metodo responsavel pela criação de um user")
    public ResponseEntity<String> createUser(@RequestBody @Valid UserRequestDTO user){
        UserResponseDTO retorno = userService.registerUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body("Usuário criado com sucesso");
    }

    @PostMapping("/login")
    public ResponseEntity<LoginDTO> login(@RequestBody @Valid LoginRequestDTO data) {
        UsernamePasswordAuthenticationToken usernamePassword =
                new UsernamePasswordAuthenticationToken(data.login(), data.password());
        Authentication auth = authenticationManager.authenticate(usernamePassword);
        String token = tokenService.generateToken((User) auth.getPrincipal());
        return ResponseEntity.ok(new LoginDTO(token, "Bearer"));
    }

    @GetMapping("/teste")
    public ResponseEntity<String> teste(@RequestBody @Valid LoginRequestDTO data) {
        return ResponseEntity.ok("Sucesso");
    }

}
