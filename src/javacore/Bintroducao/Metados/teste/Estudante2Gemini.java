package javacore.Bintroducao.Metados.teste;

import javacore.Bintroducao.Metados.dominio.Estudante2;
import javacore.Bintroducao.Metados.dominio.calculaMediaE;
import javacore.Bintroducao.Metados.dominio.estaAprovado;
import javacore.Bintroducao.Metados.dominio.imprimeDadosE;


public class Estudante2Gemini {
    public static void main(String[] args) {
        calculaMediaE calculaMediaE = new calculaMediaE();
        estaAprovado estaAprovado = new estaAprovado();
        imprimeDadosE imprimeDadosE = new imprimeDadosE();
        Estudante2 estudante2 = new Estudante2();
        estudante2.nome = "Joao";
        estudante2.matricula = "123467";
        estudante2.notas[0] = 5;
        estudante2.notas[1] = 6;
        estudante2.notas[2] = 7;

        imprimeDadosE.imprime();



    }


}
