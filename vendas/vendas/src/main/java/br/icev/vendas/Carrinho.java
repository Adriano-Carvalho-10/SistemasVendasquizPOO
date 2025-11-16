package br.icev.vendas;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

public class Carrinho {

    private final Map<Produto, Integer> itens = new HashMap<>();

    public void adicionar(Produto p, int qtd) throws QuantidadeInvalidaException {
        if (qtd <= 0) {
            throw new QuantidadeInvalidaException("Quantidade deve ser maior que zero");
        }

        itens.merge(p, qtd, Integer::sum);
    }

    public int getTotalItens() {
        return itens.values().stream().mapToInt(Integer::intValue).sum();
    }


    public BigDecimal getSubtotal() {
        BigDecimal subtotal = BigDecimal.ZERO;

        for (Map.Entry<Produto, Integer> e : itens.entrySet()) {
            BigDecimal valorItem = e.getKey().getPrecoUnitario()
                    .multiply(BigDecimal.valueOf(e.getValue()));
            subtotal = subtotal.add(valorItem);
        }

        return subtotal.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getTotalCom(PoliticaDesconto politica) {
        BigDecimal subtotal = getSubtotal();
        BigDecimal valorComDesconto = politica.aplicar(subtotal)
                .setScale(2, RoundingMode.HALF_UP);

        if (valorComDesconto.compareTo(BigDecimal.ZERO) < 0) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }

        return valorComDesconto;
    }
}
