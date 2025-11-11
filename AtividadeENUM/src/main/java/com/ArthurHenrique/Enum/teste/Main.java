package com.GuilhermeLeopoldo.Enum.teste;

import com.GuilhermeLeopoldo.Enum.model.Autorizacao;
import com.GuilhermeLeopoldo.Enum.model.Usuario;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Usuario usuario = new Usuario("Guilherme", Autorizacao.GERENCIAMENTO);
        Usuario usuario2 = new Usuario("Felipe", Autorizacao.COMUM);

        usuario.exibeInfo();
        usuario2.exibeInfo();
    }
}