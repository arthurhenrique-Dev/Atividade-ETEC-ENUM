package com.GuilhermeLeopoldo.Enum.teste;

import com.GuilhermeLeopoldo.Enum.model.FormaDePagamento;
import com.GuilhermeLeopoldo.Enum.model.Cliente;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Isaac", FormaDePagamento.PIX);
        Cliente cliente2 = new Cliente("Paulo", FormaDePagamento.CRÉDITO);

        cliente.exibeInfo();
        cliente2.exibeInfo();
    }
}