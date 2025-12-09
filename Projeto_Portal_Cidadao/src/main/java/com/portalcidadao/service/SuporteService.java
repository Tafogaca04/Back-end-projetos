package com.portalcidadao.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portalcidadao.entity.Suporte;
import com.portalcidadao.repository.SuporteRepository;



@Service
public class SuporteService {
	private final SuporteRepository suporteRepository;

	@Autowired
	public  SuporteService(SuporteRepository suporteRepository) {
		this.suporteRepository=suporteRepository;
	}
	public List<Suporte> getAllSuporte(){
		return suporteRepository.findAll();
	}
	public Suporte getSuporteById(Long id) {
		Optional<Suporte>suporte = suporteRepository.findById(id);
		return suporte.orElse(null);
	}
	public Suporte salvarSuporte(Suporte suporte) {
		return suporteRepository.save(suporte);
	}
	public  Suporte updateSuporte(Long id,  Suporte updateSuporte) {
		Optional<Suporte>existingSuporte = suporteRepository.findById(id);
		if(existingSuporte.isPresent()) {
			updateSuporte.setId(id);
			return suporteRepository.save(updateSuporte);
		}
		return null;
	}
	public boolean deleteSuporte(Long id) {
		Optional<Suporte>existingSuporte = suporteRepository.findById(id);
		if(existingSuporte.isPresent()) {
			return true;
		}
		return false;
		}
	}



