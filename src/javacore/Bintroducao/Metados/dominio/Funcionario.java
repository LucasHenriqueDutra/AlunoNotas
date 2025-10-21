package javacore.Bintroducao.Metados.dominio;

public class Funcionario {
    public String nome;
    public int idade;
    public double [] salario =  new double [3];

    public void imprime(){
        System.out.println("Nome do funcionario: " + this.nome);
        System.out.println("Idade do funcionario: " + this.idade);
        for (int s = 0; s < this.salario.length; s++){
            System.out.println("Salario do funcionario: " + this.salario[s]);
        }

    }
    public void MediaSalarios(){
        double media = 0;
        for (double s: salario){
            media += s;
        }
        media = media / this.salario.length;
        System.out.println("Media Salario do Funcionario: " + media);

    }

}
