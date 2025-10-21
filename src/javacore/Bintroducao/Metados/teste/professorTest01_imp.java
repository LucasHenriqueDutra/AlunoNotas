package javacore.Bintroducao.Metados.teste;

import javacore.Bintroducao.Metados.dominio.Professor_Imp;

public class professorTest01_imp {
    public static void main(String[] args) {
        Professor_Imp prof = new Professor_Imp();
        prof.nome = "lucas";
        prof.rg = "l56656";
        prof.matricula = "2323";
        prof.dadosProf();
    }
}
