package com.restaurante.strategy.desconto;

public class SemDesconto implements DescontoStrategy{
    @Override
    public double calcularDesconto(double valor) {
        return 0;
    }
}
