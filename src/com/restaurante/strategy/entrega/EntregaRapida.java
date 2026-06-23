package com.restaurante.strategy.entrega;

public class EntregaRapida implements EntregaStrategy{

    @Override
    public double calcularTaxa() {

        return 14;
    }
}
