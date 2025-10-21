package javacore.introducao.fundametos;

import java.util.Scanner;

public class CalculoCombustivel {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double kmPorLitros = 12.5;
        double precoGasolina = 5.50;
        double precoetanol = 4.0;
        System.out.println("""
                    Escolha uma opcao para proseguirmos
                    1 - Simular Custo da Viagem
                    2 - Comparar Preços(Gasolina vs Etanol)
                    0 - Sair""");
        int opcao;

        do {
            System.out.println("""
                    Escolha uma opcao para proseguirmos
                    1 - Simular Custo da Viagem
                    2 - Comparar Preços(Gasolina vs Etanol)
                    0 - Sair""");
            opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    double distancia;
                    System.out.println("Qual é a distancia da sua viagem: ");
                    distancia = input.nextDouble();
                    double totalLitrosGasolina = distancia/kmPorLitros;
                    totalLitrosGasolina = totalLitrosGasolina * precoGasolina;



                    double totalLitrosEtanol = distancia/kmPorLitros;
                    totalLitrosEtanol = totalLitrosEtanol * precoetanol;
                    System.out.println("Custo total na Gasolina é: " + totalLitrosGasolina);
                    System.out.println("Custo total no Etanol é: " + totalLitrosEtanol);
                    break;

                case 2:
                    System.out.println("Qual o preço atual da gasolina?");
                    precoGasolina = input.nextDouble();
                    System.out.println("Qual o preço do etanol?");
                    precoetanol = input.nextDouble();
                    if (precoetanol <= precoGasolina * 0.7){
                        System.out.println("Compensa colocar etanol");
                    }
                    else {
                        System.out.println("Compensa gasolina");
                    }
                    break;
            }
            System.out.println("-------------------------------------------------------------------------");
        }while(opcao != 0);

    }
}
