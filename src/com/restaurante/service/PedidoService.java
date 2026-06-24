package com.restaurante.service;

//importando os packeges de outras classes
import com.restaurante.model.pagamento.Pagamento;
import com.restaurante.model.pedido.ItemPedido;
import com.restaurante.model.pedido.Pedido;

import com.restaurante.strategy.desconto.DescontoStrategy;
import com.restaurante.strategy.desconto.SemDesconto;
import com.restaurante.strategy.desconto.PromocaoDaCasa;

import com.restaurante.strategy.entrega.EntregaStrategy;
import com.restaurante.strategy.entrega.RetiradaBalcao;
import com.restaurante.strategy.entrega.EntregaBairro;
import com.restaurante.strategy.entrega.EntregaRapida;



import java.util.ArrayList;

public class PedidoService {

    ArrayList<Pedido> pedidos = new ArrayList<>();
    ClienteService clienteService;
    ProdutoService produtoService;

    public PedidoService(ClienteService clienteService, ProdutoService produtoService) {
        this.clienteService = clienteService;
        this.produtoService = produtoService;
    }

    public void inicio() {
        int opcao = 0;

        do {
            System.out.println("---- PEDIDOS RU ----");
            System.out.println("1 - Adicionar um pedido");
            System.out.println("2 - Listar pedidos");
            System.out.println("3 - Alterar status do pedido");
            System.out.println("4 - Remover item de um pedido");
            System.out.println("0 - Voltar");

            opcao = Integer.parseInt(IO.readln("Opção desejada: "));

            switch (opcao) {
                case 1:
                    this.adicionar();
                    break;
                case 2:
                    this.listar();
                    break;
                case 3:
                    this.alterarStatus();
                    break;
                case 4:
                    this.removerItem();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } while (opcao != 0);
    }

    public void adicionar() {
        int numero = Integer.parseInt(IO.readln("Digite o número do pedido: "));

        clienteService.listar();
        int indiceCliente = Integer.parseInt(IO.readln("Digite o índice do cliente: "));

        Pedido pedido = new Pedido();
        pedido.setNumero(numero);
        pedido.setCliente(clienteService.getClientes().get(indiceCliente));
        pedido.setStatus("Recebido");

        this.adicionarItens(pedido);
        this.calcularTotal(pedido);
        this.aplicarEntrega(pedido);
        this.aplicarDesconto(pedido);
        this.adicionarPagamento(pedido);

        pedidos.add(pedido);

        System.out.println("Pedido registrado! Já estamos preparando tudo.");
    }

    public void adicionarItens(Pedido pedido) {
        int opcao = 0;

        do {
            produtoService.listar();
            int indiceProduto = Integer.parseInt(IO.readln("Digite o índice do produto: "));
            int quantidade = Integer.parseInt(IO.readln("Digite a quantidade: "));

            ItemPedido itemPedido = new ItemPedido(produtoService.getProdutos().get(indiceProduto), quantidade);
            pedido.getItens().add(itemPedido);
            opcao = Integer.parseInt(IO.readln("Deseja adicionar outro produto? 1-Sim / 0-Não: "));

        } while (opcao != 0);
    }

    public void adicionarPagamento(Pedido pedido) {

        int opcao;

        do {
            System.out.println("FORMA DE PAGAMENTO: ");
            System.out.println("1 - Pix");
            System.out.println("2 - Dinheiro");
            System.out.println("3 - Cartão");

            opcao = Integer.parseInt(IO.readln("Escolha a forma de pagamento: "));

            if (opcao < 1 || opcao > 3) {
                System.out.println("Opção inválida! Escolha um número entre 1 e 3.");
            }

        } while (opcao < 1 || opcao > 3);

        String metodo;

        switch (opcao) {
            case 1:
                metodo = "Pix";
                break;

            case 2:
                metodo = "Dinheiro";
                break;

            default:
                metodo = "Cartão";
                break;
        }

        Pagamento pagamento = new Pagamento(1, pedido.getValorTotal(), metodo, true);
        pedido.setPagamento(pagamento);
        System.out.println("Pagamento escolhido: " + metodo);
    }

    public void calcularTotal(Pedido pedido) {
        double total = 0;
        for (int i = 0; i < pedido.getItens().size(); i++) {
            total += pedido.getItens().get(i).getProduto().getPreco() * pedido.getItens().get(i).getQuantidade();
        }
        pedido.setValorTotal(total);
    }

    public void listar() {
        for (int i = 0; i < pedidos.size(); i++) {
            System.out.println("Índice do pedido: " + i);
            System.out.println(pedidos.get(i));
        }
    }

    public void alterarStatus() {
        this.listar();

        int indice = Integer.parseInt(IO.readln("Digite o índice do pedido: "));
        String status = IO.readln("Digite o novo status: ");

        pedidos.get(indice).setStatus(status);

        System.out.println("Status alterado com sucesso!");

        pedidos.get(indice).getCliente().enviarNotificacao("Seu pedido agora está com status: " + status);
    }

    public void removerItem() {
        this.listar();

        int indicePedido = Integer.parseInt(IO.readln("Digite o índice do pedido: "));

        Pedido pedido = pedidos.get(indicePedido);

        for (int i = 0; i < pedido.getItens().size(); i++) {
            System.out.println("Índice do item: " + i);
            System.out.println(pedido.getItens().get(i));
        }

        int indiceItem = Integer.parseInt(IO.readln("Digite o índice do item que deseja remover: "));

        pedido.getItens().remove(indiceItem);

        this.calcularTotal(pedido);

        System.out.println("Item removido com sucesso!");
        System.out.printf("Novo total do pedido: R$ %.2f%n", pedido.getValorTotal());
    }

    public void aplicarDesconto(Pedido pedido) {
        System.out.println("CUPOM DE DESCONTO");
        System.out.println("1 - Sem desconto");
        System.out.println("2 - Promoção da casa: 10% de desconto");

        int opcao = Integer.parseInt(IO.readln("Escolha uma opção: "));

        DescontoStrategy descontoStrategy;

        if (opcao == 2) {
            descontoStrategy = new PromocaoDaCasa();
        }
        else {
            descontoStrategy = new SemDesconto();
        }

        double desconto = descontoStrategy.calcularDesconto(pedido.getValorTotal());
        double valorFinal = pedido.getValorTotal() - desconto;

        pedido.setValorTotal(valorFinal);

        System.out.printf("Desconto aplicado: R$ %.2f%n", desconto);
        System.out.printf("Valor final: R$ %.2f%n", pedido.getValorTotal());
    }

    public void aplicarEntrega(Pedido pedido) {
        System.out.println("ESCOLHA O TIPO DE ENTREGA");
        System.out.println("1 - Retirar no balcão");
        System.out.println("2 - Entrega pelo bairro = R$ 7,00");
        System.out.println("3 - Entrega rápida = R$ 14,00");

        int opcao = Integer.parseInt(IO.readln("Escolha uma opção: "));

        EntregaStrategy entregaStrategy;

        if (opcao == 1) {
            entregaStrategy = new RetiradaBalcao();
        }
        else if (opcao == 2) {
            entregaStrategy = new EntregaBairro();
        }
        else {
            entregaStrategy = new EntregaRapida();
        }
        double taxaEntrega = entregaStrategy.calcularTaxa();
        pedido.setValorTotal(pedido.getValorTotal() + taxaEntrega);

        //resultado em real vai sair somente com 2 numeros depois da virgula
        System.out.printf("Taxa de entrega: R$ %.2f%n", taxaEntrega);
        System.out.printf("Valor com entrega: R$ %.2f%n", pedido.getValorTotal());
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }
}