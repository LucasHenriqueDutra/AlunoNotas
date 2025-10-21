package javacore.Bintroducao.Metados.teste;

import javacore.Bintroducao.Metados.dominio.Aluno;

public class AlunoFinal {
    public static void main(String[] args) {
        Aluno alunoref1 =  new Aluno();
        Aluno alunoref2 = new Aluno();

        alunoref1.nome = "Maria";
        alunoref1.matricula = 1234;
        alunoref1.nota1 = 9.0;
        alunoref1.nota2 = 8.5;
        alunoref2.nome = "Joao";
        alunoref2.matricula = 4321;
        alunoref2.nota1 = 4.0;
        alunoref2.nota2 = 5.5;

        alunoref1.mostrarDados();
        alunoref2.mostrarDados();

        System.out.println("----------------------------------");

        double resultado = alunoref1.calcularMedia();
        System.out.println("A sua media é: " + resultado);
        double resultado2 = alunoref2.calcularMedia();
        System.out.println(" A sua media e: " + resultado2);
    }



}
