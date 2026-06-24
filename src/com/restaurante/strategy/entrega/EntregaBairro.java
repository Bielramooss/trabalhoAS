package com.restaurante.strategy.entrega;

public class EntregaBairro implements EntregaStrategy{;
    @Override
    public double calcularTaxa() {
        return 7;
    }
}
