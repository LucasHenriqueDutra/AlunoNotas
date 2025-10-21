package javacore.Bintroducao.Metados.teste;

import javacore.Bintroducao.Metados.dominio.Funcionario;

public class FuncioanrioTest01 {
    public static void main(String[] args) {
        Funcionario f = new Funcionario();
        f.nome = "Joao";
        f.idade = 12;
        f.salario = new double[]{1003, 987.90, 3112.98};

        f.imprime();
        f.MediaSalarios();    }


}
