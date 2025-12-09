package com.ferramentas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ferramentas.entity.Estoque;
import com.ferramentas.repository.EstoqueRepository;

@Service
public class EstoqueService {

    private final EstoqueRepository estoqueRepository;

    @Autowired
    public EstoqueService(EstoqueRepository estoqueRepository) {
        this.estoqueRepository = estoqueRepository;
    }

    public List<Estoque> getAllEstoques() {
        return estoqueRepository.findAll();
    }

    public Estoque getEstoqueById(Long id) {
        Optional<Estoque> estoque = estoqueRepository.findById(id);
        return estoque.orElse(null);
    }

    public Estoque salvarEstoque(Estoque estoque) {
        return estoqueRepository.save(estoque);
    }

    public Estoque updateEstoque(Long id, Estoque updatedEstoque) {
        Optional<Estoque> existingEstoque = estoqueRepository.findById(id);
        if (existingEstoque.isPresent()) {
            updatedEstoque.setIdEstoque(id);
            return estoqueRepository.save(updatedEstoque);
        }
        return null;
    }

    public boolean deleteEstoque(Long id) {
        Optional<Estoque> existingEstoque = estoqueRepository.findById(id);
        if (existingEstoque.isPresent()) {
            estoqueRepository.deleteById(id);
            return true;
        }
        return false;
    }
}