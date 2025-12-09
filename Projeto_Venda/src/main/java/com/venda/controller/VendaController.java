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
import org.springframework.web.bind.annotation.RestController;

import com.venda.entity.Venda;
import com.venda.service.VendaService;

import jakarta.validation.Valid;

@RestController
	@RequestMapping("/venda")
	public class VendaController {
		@Autowired
		private  final VendaService vendaService;
		
	
		public VendaController(VendaService vendaService) {
			this.vendaService = vendaService;

		}

	@GetMapping("/id")
	public ResponseEntity<Venda> buscaVendaControlId(@PathVariable Long id) {
		Venda venda = vendaService.buscaVendaId(id);
		if(venda != null) {
			return ResponseEntity.ok(venda);
		}
		
		else {
			return ResponseEntity.notFound().build();
		}
	}
	@GetMapping("/")
	public ResponseEntity<List<Venda>> buscaTodosVendaControl(){
		List<Venda> Venda = vendaService.buscaTodosVenda();
		return ResponseEntity.ok(Venda);
	}
	@PostMapping("/")
	public ResponseEntity<Venda>salvaVendaControl(@RequestBody @Valid Venda venda){
		Venda salvaVenda =vendaService.salvaVenda(venda);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvaVenda);
	}
	@PutMapping("/{id}")
	public ResponseEntity<Venda>alteraVendaControl(@PathVariable Long id,@RequestBody @Valid Venda venda ){
		Venda alteraVenda=vendaService.alterarVenda(id, venda);
		if(alteraVenda!= null) {
			return ResponseEntity.ok(venda);
		}
		else {
		return ResponseEntity.notFound()
	.build();
		}
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Venda>apagarVendaControl(@PathVariable Long id){
		boolean apagar = vendaService.apagarVenda(id);
		if(apagar) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
	}

