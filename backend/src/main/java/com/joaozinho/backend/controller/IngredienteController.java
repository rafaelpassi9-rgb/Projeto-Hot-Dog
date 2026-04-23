package com.joaozinho.backend.controller;

import com.joaozinho.backend.model.Ingrediente;
import com.joaozinho.backend.repository.IngredienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ingredientes") // A URL agora é /ingredientes
@CrossOrigin(origins = "*") // Permite acesso do Front-end
public class IngredienteController {

    @Autowired
    private IngredienteRepository repository;

    // Lista todos os ingredientes do estoque
    @GetMapping
    public List<Ingrediente> listarTodos() {
        return repository.findAll();
    }

    // Cadastra um novo ingrediente (ex: Pão, Salsicha)
    @PostMapping
    public Ingrediente cadastrar(@RequestBody Ingrediente ingrediente) {
        return repository.save(ingrediente);
    }
    @PutMapping("/{id}")
    public Ingrediente atualizarEstoque(@PathVariable Long id, @RequestBody Ingrediente ingredienteAtualizado) {

        // Busca o ingrediente antigo no banco (usando 'repository' minúsculo)
        Ingrediente ingredienteExistente = repository.findById(id).orElseThrow();

        // Troca a quantidade velha pela nova que o React mandou
        ingredienteExistente.setQuantidadeEstoque(ingredienteAtualizado.getQuantidadeEstoque());

        // Salva a atualização (usando 'repository' minúsculo)
        return repository.save(ingredienteExistente);
    }
}