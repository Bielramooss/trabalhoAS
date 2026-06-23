package com.restaurante.service;

import com.restaurante.model.usuario.Cliente;
import java.util.ArrayList;

public class ClienteService {

    ArrayList<Cliente> clientes = new ArrayList<>();

    public void inicio() {
        int opcao = 0;

        do {
            System.out.println("---- CADASTRO DE CLIENTES ----");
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
        int id = Integer.parseInt(IO.readln("Digite o ID do cliente: "));
        String nome = IO.readln("Digite o nome do cliente: ");
        String telefone = IO.readln("Digite o telefone do cliente: ");
        String endereco = IO.readln("Digite o endereço do cliente: ");

        Cliente cliente = new Cliente(id, nome, telefone, endereco);
        clientes.add(cliente);

        System.out.println("Cliente cadastrado com sucesso!");
    }

    public void listar() {
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println("Índice do cliente: " + i);
            System.out.println(clientes.get(i));
        }
    }

    public void editar() {
        this.listar();
        int indice = Integer.parseInt(IO.readln("Digite o índice do cliente que deseja editar: "));
        clientes.get(indice).setNome(IO.readln("Digite o novo nome do Cliente: "));
        clientes.get(indice).setTelefone(IO.readln("Digite o novo telefone do Cliente: "));
        clientes.get(indice).setEndereco(IO.readln("Digite o novo endereço do Cliente: "));
        System.out.println("Cliente editado com sucesso!");
    }

    public void remover() {
        this.listar();
        int indice = Integer.parseInt(IO.readln("Digite o índice do cliente que deseja remover: "));
        clientes.remove(indice);
        System.out.println("Cliente removido com sucesso!");
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }
}