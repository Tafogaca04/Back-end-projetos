package com.presenca.controller;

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

import com.presenca.entity.Presenca;
import com.presenca.service.PresencaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/presenca")
@Tag( name="Modulo Lista de Presença",description="API DE CONTROLE DE PRESENÇA")
public class PresencaController {
    @Autowired
    private final PresencaService presencaService;
    

    public PresencaController(PresencaService presencaService) {
        this.presencaService = presencaService;
    }
    @Operation(summary="Localizar Presença por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Presenca> getProductById(@PathVariable Long id) {
    	Presenca presenca = presencaService.getPresencaById(id);
        if (presenca != null) {
            return ResponseEntity.ok(presenca);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @Operation(summary="Localizar presença")
    @GetMapping("/")
    public ResponseEntity<List<Presenca>> getAllPresenca() {
        List<Presenca> presenca = presencaService.getAllPresenca();
        return ResponseEntity.ok(presenca);
    }
    @Operation(summary="Postar presença")
    @PostMapping("/")
    public ResponseEntity<Presenca> criarPresenca(@RequestBody @Valid Presenca presenca) {
    	Presenca criarPresenca = presencaService.salvarPresenca(presenca);
        return ResponseEntity.status(HttpStatus.CREATED).body(criarPresenca);
    }
   
    @Operation(summary="Alterar presença por ID")
    @PutMapping("/{id}")
    public ResponseEntity<Presenca> updatePresenca(@PathVariable Long id, @RequestBody @Valid Presenca presenca) {
    	Presenca updatedPresenca = presencaService.updatePresenca(id, presenca);
        if (updatedPresenca != null) {
            return ResponseEntity.ok(updatedPresenca);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @Operation(summary="Deletar presença por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Presenca> deletePresenca(@PathVariable Long id) {
        boolean deleted = presencaService.deletePresenca(id);
        if (deleted) {
        	 return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); 
        } else {
            return ResponseEntity.notFound().build();
        }
    
}
    }
