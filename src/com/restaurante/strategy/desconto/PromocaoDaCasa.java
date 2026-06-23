package com.restaurante.strategy.desconto;

public class PromocaoDaCasa implements DescontoStrategy{

    @Override
    public double calcularDesconto(double valor) {

        return valor * 0.10;
    }
}
