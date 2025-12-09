package com.venda.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.venda.entity.Venda;
import com.venda.repository.VendaRepository;

@Service
public class VendaService {
	@Autowired
	private final VendaRepository vendaRepository;

	public VendaService(VendaRepository vendaRepository) {
		this.vendaRepository = vendaRepository;
	}
	public List<Venda>buscaTodosVenda(){
		return vendaRepository.findAll();
		
	}
	public Venda buscaVendaId(Long id) {
		Optional<Venda>Venda = vendaRepository.findById(id);
		return Venda.orElse(null);
	}
	public Venda salvaVenda(Venda venda){
		return vendaRepository.save(venda);
	}
	public Venda alterarVenda(Long id, Venda alterarV) {
		Optional<Venda>existeVenda = vendaRepository.findById(id);
		if(existeVenda.isPresent()) {
			alterarV.setId(id);
			return vendaRepository.save(alterarV);
		}
		return null;
	}
	public boolean apagarVenda(Long id) {
		Optional<Venda>existeVenda = vendaRepository.findById(id);
		if(existeVenda.isPresent()) {
			vendaRepository.deleteById(id);
			return true;
		}
		return false;
	}

}
