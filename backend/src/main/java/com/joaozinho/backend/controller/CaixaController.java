package com.joaozinho.backend.controller;

import com.joaozinho.backend.model.Caixa;
import com.joaozinho.backend.repository.CaixaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/caixa")
@CrossOrigin(origins = "*")
public class CaixaController {

    @Autowired
    private CaixaRepository caixaRepository;

    // 1. O React vai perguntar toda hora: "O caixa tá aberto?"
    @GetMapping("/status")
    public Caixa checarStatus() {
        return caixaRepository.findFirstByStatusOrderByIdDesc("ABERTO").orElse(null);
    }

    // 2. O botão de ABRIR CAIXA
    @PostMapping("/abrir")
    public Caixa abrirCaixa() {
        // Trava para não abrir dois caixas ao mesmo tempo
        Caixa caixaAberto = caixaRepository.findFirstByStatusOrderByIdDesc("ABERTO").orElse(null);
        if (caixaAberto != null) return caixaAberto;

        // Como a sua classe já define os valores iniciais, é só instanciar e salvar!
        Caixa novoCaixa = new Caixa();
        return caixaRepository.save(novoCaixa);
    }

    // 3. O botão de FECHAR CAIXA
    @PutMapping("/fechar")
    public Caixa fecharCaixa() {
        Caixa caixaAberto = caixaRepository.findFirstByStatusOrderByIdDesc("ABERTO").orElseThrow();

        caixaAberto.setStatus("FECHADO");
        caixaAberto.setDataFechamento(LocalDateTime.now());

        return caixaRepository.save(caixaAberto);
    }
}