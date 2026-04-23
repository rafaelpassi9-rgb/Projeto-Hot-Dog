package com.joaozinho.backend.repository;

import com.joaozinho.backend.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List; //Esta é a linha que faltava!


public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    List<Produto> findByAtivoTrue();
    List<Produto> findByAtivoFalse();
}
