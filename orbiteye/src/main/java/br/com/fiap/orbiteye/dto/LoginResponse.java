package br.com.fiap.orbiteye.dto;

/*
 * DTO devolvido após autenticação.
 */
public class LoginResponse {

    private String token;

    public LoginResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }
}