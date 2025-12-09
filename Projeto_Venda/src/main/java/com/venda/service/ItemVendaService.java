package com.venda.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.venda.entity.Itemvenda;
import com.venda.repository.ItemVendaRepository;

@Service
public class ItemVendaService {
	@Autowired
	private final ItemVendaRepository ItemVendaRepository;

	public ItemVendaService(ItemVendaRepository ItemVendaRepository) {
		this.ItemVendaRepository = ItemVendaRepository;
	}
	public List<Itemvenda>buscaTodosItemVenda(){
		return ItemVendaRepository.findAll();
		
	}
	public Itemvenda buscaItemVendaId(Long id) {
		Optional<Itemvenda>ItemVenda = ItemVendaRepository.findById(id);
		return ItemVenda.orElse(null);
	}
	public Itemvenda salvaItemVenda(Itemvenda itemvenda){
		return ItemVendaRepository.save(itemvenda);
	}
	public Itemvenda alterarItemVenda(Long id, Itemvenda alterarV) {
		Optional<Itemvenda>existeItemVenda = ItemVendaRepository.findById(id);
		if(existeItemVenda.isPresent()) {
			alterarV.setId(id);
			return ItemVendaRepository.save(alterarV);
		}
		return null;
	}
	public boolean apagarItemVenda(Long id) {
		Optional<Itemvenda>existeItemVenda = ItemVendaRepository.findById(id);
		if(existeItemVenda.isPresent()) {
			ItemVendaRepository.deleteById(id);
			return true;
		}
		return false;
	}

}
