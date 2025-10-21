package javacore.Aintroducaoclasses.test;

import javacore.Aintroducaoclasses.dominio.Carro;

public class CarroTest2 {
    public static void main(String[] args) {
        Carro carro2 = new Carro();
        carro2.nome = "Sonata";
        carro2.modelo = "Conversivel";
        carro2.ano = 2021;
        System.out.println("Nome: " + carro2.nome + "\n Modelo: " + carro2.modelo + "\nAno: " + carro2.ano);
    }
}
