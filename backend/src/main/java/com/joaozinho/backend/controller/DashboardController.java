package com.joaozinho.backend.controller;

import com.joaozinho.backend.dto.RelatorioItemDTO;
import com.joaozinho.backend.repository.ItemPedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    @Autowired
    private ItemPedidoRepository itemPedidoRepository;

    // A URL vai ficar assim: /dashboard/relatorio?inicio=2026-04-01&fim=2026-04-30
    @GetMapping("/relatorio")
    public List<RelatorioItemDTO> gerarRelatorio(
            @RequestParam("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam("fim") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim) {

        // O Java pega o dia escolhido e coloca a hora inicial (00:00:00) e final (23:59:59)
        LocalDateTime inicioDoDia = dataInicio.atStartOfDay();
        LocalDateTime fimDoDia = dataFim.atTime(LocalTime.MAX);

        // Pede para o almoxarife fazer a conta lá no banco de dados e devolver a lista pronta
        return itemPedidoRepository.somarItensVendidosNoPeriodo(inicioDoDia, fimDoDia);
    }
}