package br.icev.vendas;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;
import br.icev.vendas.excecoes.SemEstoqueException;

import java.util.HashMap;
import java.util.Map;

public class Estoque {

    private final Map<String, Integer> itens = new HashMap<>();

    public void adicionarEstoque(String codigoProduto, int quantidade) throws QuantidadeInvalidaException {
        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade deve ser maior que zero");
        }
        int atual = itens.getOrDefault(codigoProduto, 0);
        itens.put(codigoProduto, atual + quantidade);
    }

    public int getDisponivel(String codigoProduto) {
        return itens.getOrDefault(codigoProduto, 0);
    }

    public void reservar(String codigoProduto, Integer quantidade) throws QuantidadeInvalidaException, SemEstoqueException {
        if (quantidade == null || quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade deve ser maior que zero");
        }

        int atual = getDisponivel(codigoProduto); // 0 se não existir

        if (atual < quantidade) {
            throw new SemEstoqueException("Sem estoque para " + codigoProduto);
        }

        itens.put(codigoProduto, atual - quantidade);
    }
}