package com.presenca.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.presenca.entity.Presenca;
import com.presenca.repository.PresencaRepository;




	@Service
	public class PresencaService {
		 @Autowired
	    private final PresencaRepository presencaRepository;
	    
	   
	    public PresencaService(PresencaRepository presencaRepository) {
	        this.presencaRepository = presencaRepository;
	    }

	    public List<Presenca> getAllPresenca() {
	        return presencaRepository.findAll();
	    }

	    public Presenca getPresencaById(Long id) {
	        Optional<Presenca> presenca= presencaRepository.findById(id);
	        return presenca.orElse(null);
	    }

	    public Presenca salvarPresenca(Presenca presenca) {
	        return presencaRepository.save(presenca);
	    }

	    public Presenca updatePresenca(Long id, Presenca updatedPresenca) {
	        Optional<Presenca> existingPresenca = presencaRepository.findById(id);
	        if (existingPresenca.isPresent()) {
	            updatedPresenca.setId(id);
	            return presencaRepository.save(updatedPresenca);
	        }
	        return null;
	    }

	    public boolean deletePresenca(Long id) {
	        Optional<Presenca> existingPresenca = presencaRepository.findById(id);
	        if (existingPresenca.isPresent()) {
	            presencaRepository.deleteById(id);
	            return true;
	        }
	        return false;
	    }
	}