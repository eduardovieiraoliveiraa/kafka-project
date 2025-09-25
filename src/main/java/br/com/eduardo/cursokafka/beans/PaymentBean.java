package br.com.eduardo.cursokafka.beans;

import java.math.BigDecimal;

/**
 * 
 * @author eduardooliveira
 *
 */

public class PaymentBean {
	
	private String id;
    private BigDecimal valor;
    private String metodo; // cartão, pix, boleto

    public PaymentBean() {
    }

    public PaymentBean(String id, BigDecimal valor, String metodo) {
        this.id = id;
        this.valor = valor;
        this.metodo = metodo;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }

    public String getMetodo() { return metodo; }
    public void setMetodo(String metodo) { this.metodo = metodo; }

    @Override
    public String toString() {
        return "Pagamento{" +
                "id='" + id + '\'' +
                ", valor=" + valor +
                ", metodo='" + metodo + '\'' +
                '}';
    }

}
