package com.GuilhermeLeopoldo.Enum.model;

public class Cliente {

    private String nome;
    private int Ano;
    private Turno turno; // USO DO ENUM PARA VERIFICAÇÃO DE TURNO

    public Cliente(String nome, Turno turno) {
        this.nome = nome;
        this.turno = turno;
    }
    public void exibeInfo(){
        System.out.println("Nome: " + getNome() + " Permissao: " + getTurno());
    }

    public String getNome() {
        return nome;
    }

    public Turno getTurno() {
        return turno;
    }
}
