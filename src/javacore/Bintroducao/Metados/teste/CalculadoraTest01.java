package javacore.Bintroducao.Metados.teste;

import javacore.Bintroducao.Metados.dominio.Calculadora;

public class CalculadoraTest01 {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        calculadora.somaDoisNumeros();
        System.out.println("Finalizando calculadora");
        System.out.println("retomando calculadora");
        calculadora.subtrairDoisNumeros();
    }
}
