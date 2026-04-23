package com.joaozinho.backend.controller;

import com.joaozinho.backend.model.Usuario;
import com.joaozinho.backend.repository.UsuarioRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // A Rota que o React vai chamar para tentar logar
    @PostMapping("/login")
    public ResponseEntity<Usuario> fazerLogin(@RequestBody Usuario tentativaLogin) {

        Usuario usuarioValidado = usuarioRepository
                .findByLoginAndSenha(tentativaLogin.getLogin(), tentativaLogin.getSenha())
                .orElse(null);

        if (usuarioValidado != null) {
            return ResponseEntity.ok(usuarioValidado); // Retorna 200 OK (Senha certa)
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build(); // Retorna 401 (Erro)
        }
    }

    // --- SCRIPT DE SEGURANÇA (Gera o primeiro admin sozinho) ---
    @PostConstruct
    public void gerarAdminPadrao() {
        if (usuarioRepository.count() == 0) {
            Usuario admin = new Usuario();
            admin.setNome("Administrador");
            admin.setLogin("admin");
            admin.setSenha("123");
            usuarioRepository.save(admin);
            System.out.println("🤖 Primeiro acesso gerado: Usuário: admin | Senha: 123");
        }
    }
}