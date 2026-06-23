package com.restaurante.service;

import com.restaurante.model.produto.Produto;
import java.util.ArrayList;

public class ProdutoService {

    ArrayList<Produto> produtos = new ArrayList<>();

    public void inicio() {
        int opcao = 0;

        do {
            System.out.println("---- CADASTRAR PRODUTO ----");
            System.out.println("1 - Adicionar");
            System.out.println("2 - Editar");
            System.out.println("3 - Remover");
            System.out.println("4 - Listar");
            System.out.println("0 - Voltar");

            opcao = Integer.parseInt(IO.readln("Opção desejada: "));

            switch (opcao) {
                case 1:
                    this.adicionar();
                    break;
                case 2:
                    this.editar();
                    break;
                case 3:
                    this.remover();
                    break;
                case 4:
                    this.listar();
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
        int id = Integer.parseInt(IO.readln("Digite o ID do produto: "));
        String nome = IO.readln("Digite o nome do produto: ");
        double preco = Double.parseDouble(IO.readln("Digite o preço do produto: "));

        Produto produto = new Produto(id, nome, preco);
        produtos.add(produto);

        System.out.println("Produto cadastrado com sucesso!");
    }

    public void listar() {
        for (int i = 0; i < produtos.size(); i++) {
            System.out.println("Índice do produto: " + i);
            System.out.println(produtos.get(i));
        }
    }

    public void editar() {
        this.listar();
        int indice = Integer.parseInt(IO.readln("Digite o índice do produto que deseja editar: "));
        produtos.get(indice).setNome(IO.readln("Digite o novo nome: "));
        produtos.get(indice).setPreco(Double.parseDouble(IO.readln("Digite o novo preço: ")));
        System.out.println("Produto editado com sucesso!");
    }

    public void remover() {
        this.listar();
        int indice = Integer.parseInt(IO.readln("Digite o índice do produto que deseja remover: "));
        produtos.remove(indice);
        System.out.println("Produto removido com sucesso!");
    }

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }
}