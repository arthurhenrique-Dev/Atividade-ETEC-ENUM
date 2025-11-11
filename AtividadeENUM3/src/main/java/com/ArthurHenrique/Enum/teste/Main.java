package com.GuilhermeLeopoldo.Enum.teste;

import com.GuilhermeLeopoldo.Enum.model.Cliente;
import com.GuilhermeLeopoldo.Enum.model.Turno;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Palloma", Turno.NOTURNO);
        Cliente cliente2 = new Cliente("Rebeca", Turno.NOTURNO);

        cliente.exibeInfo();
        cliente2.exibeInfo();
    }
}