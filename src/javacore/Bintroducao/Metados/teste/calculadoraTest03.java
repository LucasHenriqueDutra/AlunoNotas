package javacore.Bintroducao.Metados.teste;

import javacore.Bintroducao.Metados.dominio.Calculadora;

public class calculadoraTest03 {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        double result = calculadora.dividirDoisNumeros2(0, 1);
        System.out.println(result);
    }
}
