package com.portalcidadao.controller;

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

import com.portalcidadao.entity.Suporte;
import com.portalcidadao.service.SuporteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
@Tag(name ="Suporte",description = "API REST DE GERENCIAMENTO DE SUPORTE")
@RestController
@RequestMapping("/suporte")
public class SuporteController {
	private final SuporteService suporteService;

	@Autowired
	public SuporteController(SuporteService suporteService) {
		this.suporteService = suporteService;
	}

	@GetMapping("/{id}")
	@Operation(summary = "Localiza suporte por ID")
	public ResponseEntity<Suporte> buscaSuporteControlId(@PathVariable Long id) {
		Suporte suporte = suporteService.getSuporteById(id);
		if (suporte != null) {
			return ResponseEntity.ok(suporte);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	@Operation(summary = "Apresenta todos os suportes")
	public ResponseEntity<List<Suporte>> buscaTodosSuportesControl() {
		List<Suporte> suportes = suporteService.getAllSuporte();
		return ResponseEntity.ok(suportes);
	}

	@PostMapping("/")
	@Operation(summary = "Cadastra todos os suportes")
	public ResponseEntity<Suporte> salvaSuportesControl(@RequestBody @Valid Suporte suporte) {
		Suporte salvaSuporte = suporteService.salvarSuporte(suporte);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvaSuporte);
	}

	@PutMapping("/{id}")
	@Operation(summary="Altera um suporte")
	public ResponseEntity<Suporte> alteraSuporteControl(@PathVariable Long id, @RequestBody Suporte suporte) {
		Suporte alterarSuporte = suporteService.updateSuporte(id, suporte);
		if (alterarSuporte != null) {
			return ResponseEntity.ok(suporte);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	@Operation(summary = "Exclui um suporte")
	public ResponseEntity<Suporte> apagaSuporteControl(@PathVariable Long id) {
		boolean apagar = suporteService.deleteSuporte(id);
		if (apagar) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
