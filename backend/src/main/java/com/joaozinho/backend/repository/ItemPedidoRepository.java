package com.joaozinho.backend.repository;

import com.joaozinho.backend.dto.RelatorioItemDTO;
import com.joaozinho.backend.model.ItemPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {

    // Essa é a consulta avançada que vai gerar o seu Dashboard!
    @Query("SELECT new com.joaozinho.backend.dto.RelatorioItemDTO(p.nome, SUM(i.quantidade)) " +
            "FROM Pedido ped JOIN ped.itens i JOIN i.produto p " +
            "WHERE ped.dataHora >= :inicio AND ped.dataHora <= :fim " +
            "GROUP BY p.nome")
    List<RelatorioItemDTO> somarItensVendidosNoPeriodo(
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim
    );
}