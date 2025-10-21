package javacore.Aintroducaoclasses.test;

import javacore.Aintroducaoclasses.dominio.Carro;

public class CarroTest1 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.nome = "Kia Cerato";
        carro1.modelo= "KOUP";
        carro1.ano = 2020;

        System.out.println("Nome: " + carro1.nome + "\n Modelo: " + carro1.modelo + "\nAno: " + carro1.ano);
    }
}
