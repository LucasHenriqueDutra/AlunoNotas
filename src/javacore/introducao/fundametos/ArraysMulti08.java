package javacore.introducao.fundametos;

public class ArraysMulti08 {
    public static void main(String[] args) {
        int dias [][] = new int [4][6];
        dias[0][0] = 31;
        dias [0][1] = 30;
        dias[0][2] = 29;

        dias[1][0] = 31;
        dias[1][1] = 30;
        dias[1][2] = 29;

        dias[2][0] = 31;
        dias[2][1] = 30;
        dias[2][2] = 29;
        for (int[] arraybase : dias)
            for(int num: arraybase){
                System.out.println(num);

        }

        }

    }

