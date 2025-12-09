package com.portalcidadao.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portalcidadao.entity.Cidadao;
import com.portalcidadao.repository.CidadaoRepository;



@Service
public class CidadaoService {

		private final CidadaoRepository cidadaoRepository;
		
		// --- NOVO MÉTODO DE AUTENTICAÇÃO ---
	    public Cidadao authenticate(String username, String password) {
	       Cidadao user = cidadaoRepository.findByUsername(username);

	        // Verifica se o usuário existe e se a senha corresponde
	        if (user != null && user.getSenha().equals(password)) {
	            // IMPORTANTE: Em um projeto real, você usaria um comparador de hash de senhas aqui.
	            return user;
	        }
	        // Retorna null se a autenticação falhar
	        return null;
	    }

		@Autowired
		public  CidadaoService(CidadaoRepository cidadaoRepository) {
			this.cidadaoRepository=cidadaoRepository;
		}
		public List<Cidadao> getAllCidadao(){
			return cidadaoRepository.findAll();
		}
		public Cidadao getCidadaoById(Long id) {
			Optional<Cidadao>cidadao = cidadaoRepository.findById(id);
			return cidadao.orElse(null);
		}
		public Cidadao salvarCidadao(Cidadao cidadao) {
			return cidadaoRepository.save(cidadao);
		}
		public  Cidadao updateCidadao(Long id,  Cidadao updateCidadao) {
			Optional<Cidadao>existingCidadao = cidadaoRepository.findById(id);
			if(existingCidadao.isPresent()) {
				updateCidadao.setId(id);
				return cidadaoRepository.save(updateCidadao);
			}
			return null;
		}
		public boolean deleteCidadao(Long id) {
			Optional<Cidadao>existingCidadao = cidadaoRepository.findById(id);
			if(existingCidadao.isPresent()) {
				cidadaoRepository.deleteById(id);
				return true;
			}
			return false;
			}
		}


