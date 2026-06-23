package com.restaurante.service;

public class RelatorioService {

    private ClienteService clienteService;
    private ProdutoService produtoService;
    private PedidoService pedidoService;

    public RelatorioService(ClienteService clienteService, ProdutoService produtoService, PedidoService pedidoService) {

        this.clienteService = clienteService;
        this.produtoService = produtoService;
        this.pedidoService = pedidoService;
    }

    public void relatorioGeral() {

        System.out.println("---- RELATÓRIOS ----");

        System.out.println("Clientes cadastrados: " + clienteService.getClientes().size());

        System.out.println("Produtos no Cardápio: " + produtoService.getProdutos().size());

        System.out.println("Pedidos realizados: " + pedidoService.getPedidos().size());

        double totalVendido = 0;

        for (int i = 0; i < pedidoService.getPedidos().size(); i++) {
            totalVendido += pedidoService.getPedidos().get(i).getValorTotal();
        }

        System.out.printf("Faturamento Total: R$ %.2f%n", totalVendido);
    }
}