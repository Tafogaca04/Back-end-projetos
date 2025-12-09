package com.hotel.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hotel.entity.Hospede;
import com.hotel.repository.HospedeRepository;

@Service
public class HospedeService {
	private final HospedeRepository hospedeRepository;

	@Autowired
	public  HospedeService(HospedeRepository hospedeRepository) {
		this.hospedeRepository=hospedeRepository;
	}
	public List<Hospede> getAllHospede(){
		return hospedeRepository.findAll();
	}
	public Hospede getHospedeById(Long id) {
		Optional<Hospede>hospede = hospedeRepository.findById(id);
		return hospede.orElse(null);
	}
	public Hospede salvarHospede(Hospede hospede) {
		return hospedeRepository.save(hospede);
	}
	public  Hospede updateHospede(Long id,  Hospede updateHospede) {
		Optional<Hospede>existingHospede = hospedeRepository.findById(id);
		if(existingHospede.isPresent()) {
			updateHospede.setId(id);
			return hospedeRepository.save(updateHospede);
		}
		return null;
	}
	public boolean deleteHospede(Long id) {
		Optional<Hospede>existingHospede = hospedeRepository.findById(id);
		if(existingHospede.isPresent()) {
			hospedeRepository.deleteById(id);
			return true;
		}
		return false;
		}
	}


