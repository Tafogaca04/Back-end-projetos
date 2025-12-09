package com.venda.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.venda.entity.Itemvenda;
import com.venda.service.ItemVendaService;

import jakarta.validation.Valid;


@RequestMapping("/IteVenda")
public class ItemVendaController {
	@Autowired
	private  final ItemVendaService itemvendaService;
	

	public ItemVendaController(	ItemVendaService itemvendaService) {
		this.itemvendaService = itemvendaService;

	}

@GetMapping("/id")
public ResponseEntity<Itemvenda> buscaItemVendaControlId(@PathVariable Long id) {
	Itemvenda Itemvenda = itemvendaService.buscaItemVendaId(id);
	if(Itemvenda != null) {
		return ResponseEntity.ok(Itemvenda);
	}
	
	else {
		return ResponseEntity.notFound().build();
	}
}
@GetMapping("/")
public ResponseEntity<List<Itemvenda>> buscaTodosItemVendaControl(){
	List<Itemvenda> Itemvenda = itemvendaService.buscaTodosItemVenda();
	return ResponseEntity.ok(Itemvenda);
}
@PostMapping("/")
public ResponseEntity<Itemvenda>salvaItemVendaControl(@RequestBody @Valid Itemvenda Itemvenda){
	Itemvenda salvaItemVenda = itemvendaService.salvaItemVenda(Itemvenda);
	return ResponseEntity.status(HttpStatus.CREATED).body(salvaItemVenda);
}
@PutMapping("/{id}")
public ResponseEntity<Itemvenda>alteraItemVendaControl(@PathVariable Long id,@RequestBody @Valid Itemvenda itemvenda ){
	Itemvenda alteraItemVenda=itemvendaService.alterarItemVenda(id,itemvenda);
	if(alteraItemVenda!= null) {
		return ResponseEntity.ok(itemvenda);
	}
	else {
	return ResponseEntity.notFound()
.build();
	}
}
@DeleteMapping("/{id}")
public ResponseEntity<Itemvenda>apagarItemVendaControl(@PathVariable Long id){
	boolean apagar = itemvendaService.apagarItemVenda(id);
	if(apagar) {
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
	else {
		return ResponseEntity.notFound().build();
	}
}
}


