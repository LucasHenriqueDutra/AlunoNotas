package javacore.Bintroducao.Metados.dominio;

import java.util.Arrays;

public class imprimeDadosE {
    Estudante2 estudante2 = new Estudante2();
    public void imprime(){
        System.out.println("--------------------------");
        System.out.println(estudante2.nome);
        System.out.println(estudante2.matricula);
        System.out.println(Arrays.toString(estudante2.notas));
    }
}
