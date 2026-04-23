package com.joaozinho.backend.controller;

import com.joaozinho.backend.model.Produto;
import com.joaozinho.backend.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
@CrossOrigin(origins = "*") // Isso permite que o seu React consiga conversar com o Java depois
public class ProdutoController {

    @Autowired
    private ProdutoRepository repository;

    // Quando o Front-end pedir um GET, ele lista todos os produtos
    @GetMapping
    public List<Produto> listarTodos() {
        return repository.findByAtivoTrue();
    }

    // Rota exclusiva para o painel de administração (Traz ativos e inativos)
    @GetMapping("/inativos")
    public List<Produto> listarInativos() {
        return repository.findByAtivoFalse(); // Puxa só os que são FALSE!
    }

    // Quando o Front-end mandar um POST, ele cadastra um produto novo
    @PostMapping
    public Produto cadastrar(@RequestBody Produto produto) {
        return repository.save(produto);
    }
    // Rota para deletar um produto pelo ID
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        repository.deleteById(id);
    }

    // Rota para EDITAR e INATIVAR um produto
    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable Long id, @RequestBody Produto produtoAtualizado) {
        // 1. O Java vai lá no banco de dados e busca o lanche antigo pelo ID
        Produto produtoExistente = repository.findById(id).orElseThrow();

        // 2. Ele substitui os dados velhos pelos novos que vieram do React
        produtoExistente.setNome(produtoAtualizado.getNome());
        produtoExistente.setPreco(produtoAtualizado.getPreco());
        produtoExistente.setCategoria(produtoAtualizado.getCategoria());
        produtoExistente.setUrlImagem(produtoAtualizado.getUrlImagem());

        // 3. É aqui que acontece a mágica da INATIVAÇÃO (muda de true para false)
        produtoExistente.setAtivo(produtoAtualizado.isAtivo());

        // 4. Salva a versão atualizada por cima da antiga no cofre
        return repository.save(produtoExistente);
    }
}