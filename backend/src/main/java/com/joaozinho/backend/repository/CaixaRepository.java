package com.joaozinho.backend.repository;

import com.joaozinho.backend.model.Caixa;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CaixaRepository extends JpaRepository<Caixa, Long> {
    // Busca o último caixa que está com o status "ABERTO"
    Optional<Caixa> findFirstByStatusOrderByIdDesc(String status);
}