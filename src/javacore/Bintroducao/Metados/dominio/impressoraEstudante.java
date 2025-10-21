package javacore.Bintroducao.Metados.dominio;

public class impressoraEstudante {
    public void imprime(Estudante estudante){
        System.out.println("---------------------------");
        estudante.nome = "Gohan";

        System.out.println(estudante.nome);
        System.out.println(estudante.sexo);
        System.out.println(estudante.idade);

    }
}
