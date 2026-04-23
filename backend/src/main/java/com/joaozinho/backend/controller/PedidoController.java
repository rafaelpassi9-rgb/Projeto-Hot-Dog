package com.joaozinho.backend.controller;

import com.joaozinho.backend.model.*;
import com.joaozinho.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
@CrossOrigin(origins = "*")
public class PedidoController {
    @Autowired
    private CaixaRepository caixaRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private IngredienteRepository ingredienteRepository;

    // Rota para ver o histórico de vendas (Dashboard)
    @GetMapping
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    // Rota para finalizar um pedido novo (O PDV)
    @PostMapping
    public Pedido finalizarPedido(@RequestBody Pedido pedido) {
        Caixa caixaAberto = caixaRepository.findFirstByStatusOrderByIdDesc("ABERTO")
                .orElseThrow(() -> new RuntimeException("Não é possível vender com o caixa fechado!"));

        // Carimba a venda atual com o ID do caixa aberto
        pedido.setCaixa(caixaAberto);

        // 1. Para cada item da nossa comanda...
        for (ItemPedido item : pedido.getItens()) {

            // 2. Buscamos o produto (ex: Hot Dog Simples) no banco para ver a receita dele
            Produto produtoReal = produtoRepository.findById(item.getProduto().getId()).orElseThrow();

            // 3. Para cada ingrediente da receita (Pão, Salsicha)...
            for (Ingrediente ingrediente : produtoReal.getIngredientes()) {

                // --- TRAVA DE SEGURANÇA: Só desconta se for Pão ou Salsicha ---
                String nomeIng = ingrediente.getNome().toLowerCase();
                if (nomeIng.contains("pão") || nomeIng.contains("pao") || nomeIng.contains("salsicha")) {

                    // 4. Fazemos a matemática: Estoque Atual - Quantidade de lanches comprados
                    int quantidadeGasta = item.getQuantidade();
                    int novoEstoque = ingrediente.getQuantidadeEstoque() - quantidadeGasta;

                    // 5. Atualizamos e salvamos o novo estoque no banco de dados!
                    ingrediente.setQuantidadeEstoque(novoEstoque);
                    ingredienteRepository.save(ingrediente);
                }
            }
        }

        // 6. Por fim, salva a comanda inteira no histórico de vendas
        return pedidoRepository.save(pedido);
    }

}