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

import com.portalcidadao.entity.Cidadao;
import com.portalcidadao.service.CidadaoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
@Tag(name ="Cidadãos",description = "API REST DE GERENCIAMENTO DE CIDADÃOS")
@RestController
@RequestMapping("/users")
public class CidadaoController {

	
		private final CidadaoService cidadaoService;
		/*/nova parte/*/
		
	    // Rota: POST /users/auth
	    @PostMapping("/auth")
	    public ResponseEntity<Cidadao> authenticate(@RequestBody Cidadao loginDetails) {
	        Cidadao authenticatedUser = cidadaoService.authenticate(loginDetails.getUsername(), loginDetails.getSenha());

	        if (authenticatedUser != null) {
	            // Retorna 200 OK com os dados do usuário (sem a senha)
	            authenticatedUser.setSenha(null); // Nunca retorne a senha para o front-end
	            return ResponseEntity.ok(authenticatedUser);
	        }
	        // Retorna 401 Unauthorized se as credenciais estiverem incorretas
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	    }
	    
	    // Rota: POST /users/register
	    @PostMapping("/register")
	    public Cidadao UseRegistro(@RequestBody Cidadao cidadao) {
	        return cidadaoService.salvarCidadao(cidadao);
	    }
	    /*/nova parte/*/
	    
	    
		@Autowired
		public CidadaoController(CidadaoService cidadaoService) {
			this.cidadaoService = cidadaoService;
		}

		@GetMapping("/{id}")
		@Operation(summary = "Localiza cidadão por ID")
		public ResponseEntity<Cidadao> buscaCidadaoControlId(@PathVariable Long id) {
			Cidadao cidadao = cidadaoService.getCidadaoById(id);
			if (cidadao != null) {
				return ResponseEntity.ok(cidadao);
			} else {
				return ResponseEntity.notFound().build();
			}
		}

		@GetMapping
		@Operation(summary = "Apresenta todos os cidadãos")
		public ResponseEntity<List<Cidadao>> buscaTodosCidadaosControl() {
			List<Cidadao> Cidadaos = cidadaoService.getAllCidadao();
			return ResponseEntity.ok(Cidadaos);
		}

		@PostMapping("/")
		@Operation(summary = "Cadastra todos os cidadãos")
		public ResponseEntity<Cidadao> salvaCidadaosControl(@RequestBody @Valid Cidadao cidadao) {
			Cidadao salvaCidadao = cidadaoService.salvarCidadao(cidadao);
			return ResponseEntity.status(HttpStatus.CREATED).body(salvaCidadao);
		}

		@PutMapping("/{id}")
		@Operation(summary="Altera um cidadão")
		public ResponseEntity<Cidadao> alteraCidadaoControl(@PathVariable Long id, @RequestBody Cidadao cidadao) {
			Cidadao alterarCidadao = cidadaoService.updateCidadao(id, cidadao);
			if (alterarCidadao != null) {
				return ResponseEntity.ok(cidadao);
			} else {
				return ResponseEntity.notFound().build();
			}
		}

		@DeleteMapping("/{id}")
		@Operation(summary = "Exclui um cidadão")
		public ResponseEntity<Cidadao> apagaCidadaoControl(@PathVariable Long id) {
			boolean apagar = cidadaoService.deleteCidadao(id);
			if (apagar) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			} else {
				return ResponseEntity.notFound().build();
			}
		}
	}
