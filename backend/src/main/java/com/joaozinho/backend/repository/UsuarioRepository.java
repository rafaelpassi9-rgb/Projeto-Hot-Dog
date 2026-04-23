package com.joaozinho.backend.repository;

import com.joaozinho.backend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Procura no banco se existe alguém com esse login E com essa senha
    Optional<Usuario> findByLoginAndSenha(String login, String senha);
}