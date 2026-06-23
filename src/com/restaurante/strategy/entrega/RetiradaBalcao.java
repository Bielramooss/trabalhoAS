package com.restaurante.strategy.entrega;

public class RetiradaBalcao implements EntregaStrategy{

    @Override
    public double calcularTaxa() {
        return 0;
    }
}
