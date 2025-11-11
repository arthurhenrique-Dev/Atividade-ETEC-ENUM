package com.GuilhermeLeopoldo.Enum.model;

public class Cliente {

    private String nome;
    private FormaDePagamento formaDePagamento; // USO DO ENUM PARA FORMA DE PAGAMENTO

    public Cliente(String nome, FormaDePagamento formaDePagamento) {
        this.nome = nome;
        this.formaDePagamento = formaDePagamento;
    }
    public void exibeInfo(){
        System.out.println("Nome: " + getNome() + " Permissao: " + getFormaDePagamento());
    }

    public String getNome() {
        return nome;
    }

    public FormaDePagamento getFormaDePagamento() {
        return formaDePagamento;
    }
}
