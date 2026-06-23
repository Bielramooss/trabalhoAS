package com.restaurante.model.pagamento;

public class Pagamento {
    private int id;
    private double valor;
    private String metodo;
    private boolean pago;

    public Pagamento() {
    }

    public Pagamento(int id, double valor, String metodo, boolean pago) {
        this.id = id;
        this.valor = valor;
        this.metodo = metodo;
        this.pago = pago;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getMetodo() {
        return metodo;
    }

    public void setMetodo(String metodo) {
        this.metodo = metodo;
    }

    public boolean isPago() {
        return pago;
    }

    public void setPago(boolean pago) {
        this.pago = pago;
    }

    @Override
    public String toString() {
        return "Pagamento{" +
                "id=" + id +
                ", valor=" + valor +
                ", metodo='" + metodo + '\'' +
                ", pago=" + pago +
                '}';
    }
}
