package com.autopecas.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autopecas.entity.Login;
import com.autopecas.repository.LoginRepository;

@Service
public class LoginService {
    @Autowired
    private LoginRepository loginRepository;
    /*
    public List<Login> getAllLogin(){
		return loginRepository.findAll();
	}
	public Login getLoginById(Long id) {
		Optional<Login>login = loginRepository.findById(id);
		return login.orElse(null);
	}
	public Login salvarLogin(Login login) {
		return loginRepository.save(login);
	}
	public  Login updateLogin(Long id,  Login updateLogin) {
		Optional<Login>existingLogin = loginRepository.findById(id);
		if(existingLogin.isPresent()) {
			updateLogin.setId(id);
			return loginRepository.save(updateLogin);
		}
		return null;
	}
	public boolean deleteLogin(Long id) {
		Optional<Login>existingLogin = loginRepository.findById(id);
		if(existingLogin.isPresent()) {
			loginRepository.deleteById(id);
			return true;
		}
		return false;
		}
	*/




    // --- NOVO MÉTODO DE AUTENTICAÇÃO ---
    public Login authenticate(String username, String password) {
        Login user = loginRepository.findByUsername(username);

        // Verifica se o usuário existe e se a senha corresponde
        if (user != null && user.getPassword().equals(password)) {
            // IMPORTANTE: Em um projeto real, você usaria um comparador de hash de senhas aqui.
            return user;
        }
        // Retorna null se a autenticação falhar
        return null;
    }

    // --- MÉTODOS DE GERENCIAMENTO (CRUD) ---
    public Login saveUser(Login login) {
        // IMPORTANTE: Em um projeto real, a senha deveria ser criptografada (hashed) aqui antes de salvar.
        return loginRepository.save(login);
    }
    
}