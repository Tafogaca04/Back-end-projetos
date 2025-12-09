package com.autopecas.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.autopecas.entity.Login;
import com.autopecas.service.LoginService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/users")
public class LoginController {
	private final LoginService loginService;

	@Autowired
	public LoginController(LoginService loginService) {
		this.loginService = loginService;
	}

	
	/* @GetMapping("/{id}")
	public ResponseEntity<Login> buscaLoginControlId(@PathVariable Long id) {
		Login login = loginService.getLoginById(id);
		if (login != null) {
			return ResponseEntity.ok(login);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Login>> buscaTodosLoginControl() {
		List<Login> Login = loginService.getAllLogin();
		return ResponseEntity.ok(Login);
	}

	@PostMapping("/register")
	public ResponseEntity<Login> salvaLoginControl(@RequestBody @Valid Login login) {
		Login salvaLogin = loginService.salvarLogin(login);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvaLogin);
	}*/

    // Rota: POST /users/auth
    @PostMapping("/auth")
    public ResponseEntity<Login> authenticate(@RequestBody Login loginDetails) {
        Login authenticatedUser = loginService.authenticate(loginDetails.getUsername(), loginDetails.getPassword());

        if (authenticatedUser != null) {
            // Retorna 200 OK com os dados do usuário (sem a senha)
            authenticatedUser.setPassword(null); // Nunca retorne a senha para o front-end
            return ResponseEntity.ok(authenticatedUser);
        }
        // Retorna 401 Unauthorized se as credenciais estiverem incorretas
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    // Rota: POST /users/register
    @PostMapping("/register")
    public Login registerUser(@RequestBody Login login) {
        return loginService.saveUser(login);
    }
    // ... outros endpoints
}

