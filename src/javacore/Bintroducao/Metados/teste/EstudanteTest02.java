package javacore.Bintroducao.Metados.teste;

import javacore.Bintroducao.Metados.dominio.Estudante;
import javacore.Bintroducao.Metados.dominio.impressoraEstudante;

public class EstudanteTest02 {
    public static void main(String[] args) {
        Estudante estudante01 = new Estudante();
        Estudante estudante02 = new Estudante();

        estudante01.nome = "Lucas";
        estudante01.sexo = 'M';
        estudante01.idade = 18;

        estudante02.nome = "Pedro";
        estudante02.sexo = 'M';
        estudante02.idade = 11;

        estudante01.imprimir();
        estudante02.imprimir();

    }
}
