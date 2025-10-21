package javacore.Bintroducao.Metados.dominio;

public class Aluno {
    public String nome;
    public int matricula;
    public Double nota2;
    public Double nota1;

    public void mostrarDados(){
        System.out.println("Nome do aluno: " + this.nome);
        System.out.println("Matricula: " + this.matricula);
        System.out.println("Nota 1: " + this.nota1);
        System.out.println("Nota 2: " + this.nota2);
    }

    public double calcularMedia(){
        double media = nota1+nota2;
        media = media/2;
        return media;
    }

}
