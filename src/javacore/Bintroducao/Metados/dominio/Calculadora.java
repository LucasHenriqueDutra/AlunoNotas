package javacore.Bintroducao.Metados.dominio;

public class Calculadora {
    public void somaDoisNumeros(){
        System.out.println(10+10);
    }
    public void subtrairDoisNumeros(){
        System.out.println(10-3);
    }
    public void multiplicarDoisNumeros(int num1, int num2){

    }
    public double dividirDoisNumeros2(double num1, double num2){
        if(num2 == 0 || num1 == 0){
            return 0;
        }
        return num1/num2;
    }
    public void AlteraDoisNumeros(int num1, int num2){
         num1 = 99;
         num2 = 33;
    }

    public void Arrayssoma(int[] numeros){
        int soma = 0;
        for(int num: numeros){
            soma += num;
        }
        System.out.println(soma);
    }
}
