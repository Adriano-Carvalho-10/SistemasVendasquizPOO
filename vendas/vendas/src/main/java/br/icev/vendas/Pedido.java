package br.icev.vendas;

import java.math.BigDecimal;
import java.util.Map;

public class Pedido {

    public enum Status { PAGO }

    private final Map<String, Integer> itens;
    private final BigDecimal totalPago;
    private final String autorizacao;
    private final Status status;

    public Pedido(Map<String, Integer> itens, BigDecimal totalPago,
                  String autorizacao, Status status) {
        this.itens = itens;
        this.totalPago = totalPago;
        this.autorizacao = autorizacao;
        this.status = status;
    }

    public BigDecimal getTotalPago() {
        return totalPago;
    }

    public String getCodigoAutorizacao() {
        return autorizacao;
    }

    public Status getStatus() {
        return status;
    }

    public int getQuantidadeItem(String codigo) {
        return itens.getOrDefault(codigo, 0);
    }
}

