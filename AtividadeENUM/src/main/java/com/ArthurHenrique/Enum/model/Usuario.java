package com.GuilhermeLeopoldo.Enum.model;

public class Usuario {

    private String nome;
    private Autorizacao autorizacao; // USO DO ENUM PARA PERMISSÃO

    public Usuario(String nome, Autorizacao autorizacao) {
        this.nome = nome;
        this.autorizacao = autorizacao;
    }

    public String getNome() {
        return nome;
    }

    public Autorizacao getAutorizacao() {
        return autorizacao;
    }

    public void exibeInfo(){
        System.out.println("Nome: " + getNome() + " Permissao: " + getAutorizacao());
    }
}
