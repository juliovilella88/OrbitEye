package br.com.fiap.orbiteye.controller;

import br.com.fiap.orbiteye.service.JwtService;
import br.com.fiap.orbiteye.dto.LoginRequest;
import br.com.fiap.orbiteye.dto.LoginResponse;
import org.springframework.web.bind.annotation.*;

/*
 * Controller responsável pela autenticação.
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    /*
     * Login simples para demonstração.
     */
    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        String token =
                jwtService.gerarToken(
                        request.getUsername()
                );

        return new LoginResponse(token);
    }
}