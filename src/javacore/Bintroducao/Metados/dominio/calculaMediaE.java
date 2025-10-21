package javacore.Bintroducao.Metados.dominio;


public class calculaMediaE {
    public double media(Estudante2 estudante2){
        double soma = 0;

        for (double notas:estudante2.notas) {
            soma += notas;

        }
        double mediafinal = soma/estudante2.notas.length;
        return mediafinal;
    }
}
