package com.restaurante.app;

import com.restaurante.service.RestauranteService;

public class Main {
    public static void main(String[] args) {
        RestauranteService restauranteService = new RestauranteService();
        restauranteService.inicio();
    }
}