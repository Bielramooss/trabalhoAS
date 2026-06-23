package com.restaurante.model.pedido;

import com.restaurante.model.usuario.Cliente;
import com.restaurante.model.pagamento.Pagamento;
import java.util.ArrayList;

public class Pedido {
    private int numero;
    private Cliente cliente;
    private Pagamento pagamento;
    private double valorTotal;
    private String status;
    private ArrayList<ItemPedido> itens = new ArrayList<>();

    public Pedido() {
    }

    public Pedido(int numero, Cliente cliente, Pagamento pagamento, double valorTotal, String status, ArrayList<ItemPedido> itens) {
        this.numero = numero;
        this.cliente = cliente;
        this.pagamento = pagamento;
        this.valorTotal = valorTotal;
        this.status = status;
        this.itens = itens;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ArrayList<ItemPedido> getItens() {
        return itens;
    }

    public void setItens(ArrayList<ItemPedido> itens) {
        this.itens = itens;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "numero=" + numero +
                ", cliente=" + cliente +
                ", pagamento=" + pagamento +
                ", valorTotal=" + valorTotal +
                ", status='" + status + '\'' +
                ", itens=" + itens +
                '}';
    }
}
