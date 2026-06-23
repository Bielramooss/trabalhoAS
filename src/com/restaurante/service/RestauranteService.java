package com.restaurante.service;

import com.restaurante.service.ClienteService;
import com.restaurante.service.ProdutoService;
import com.restaurante.service.PedidoService;
import com.restaurante.service.RelatorioService;

public class RestauranteService {

    private ClienteService clienteService = new ClienteService();
    private ProdutoService produtoService = new ProdutoService();
    private PedidoService pedidoService = new PedidoService(clienteService, produtoService);
    private RelatorioService relatorioService = new RelatorioService(clienteService, produtoService, pedidoService);

    public void inicio() {

        int opcao = 0;

        do {

            System.out.println("---- RU ULBRA ----");
            System.out.println("1 - Clientes");
            System.out.println("2 - Produtos");
            System.out.println("3 - Pedidos");
            System.out.println("4 - Relatórios");
            System.out.println("0 - Sair");

            opcao = Integer.parseInt(IO.readln("Opção desejada: "));

            switch (opcao) {

                case 1:
                    clienteService.inicio();
                    break;

                case 2:
                    produtoService.inicio();
                    break;

                case 3:
                    pedidoService.inicio();
                    break;

                case 4:
                    relatorioService.relatorioGeral();
                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } while (opcao != 0);
    }
}



