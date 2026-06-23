package com.restaurante.model.usuario;

public class Cliente extends Usuario{
    private String endereco;

    public Cliente(String endereco) {
        this.endereco = endereco;
    }

    public Cliente(int id, String nome, String telefone, String endereco) {
        super(id, nome, telefone);
        this.endereco = endereco;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + getId() +
                ", nome='" + getNome() + '\'' +
                ", telefone='" + getTelefone() + '\'' +
                ", endereco='" + endereco + '\'' +
                '}';
    }
}
