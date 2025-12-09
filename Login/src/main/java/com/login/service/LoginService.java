package com.login.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.login.entity.Login;
import com.login.repository.LoginRepository;



@Service
public class LoginService {
	private final LoginRepository loginRepository;

	@Autowired
	public  LoginService(LoginRepository loginRepository) {
		this.loginRepository=loginRepository;
	}
	//*//

	public Login authenticate(String username,String password) {
		Login user = loginRepository.findByUsername(username);
		if (user != null && user.getPassword().equals(password)){
			return user;	
		}
	return null;
	}
	//*//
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
	}


