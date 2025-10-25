import java.util.Scanner;

public class Matrizes {

    public static void main() {

        criarMatriz();

    }



    public static void criarMatriz () {

        int[][] matriz = new int[][] {
                {(int)(Math.random() * 10),(int)(Math.random() * 10),(int)(Math.random() * 10)},
                {(int)(Math.random() * 10),(int)(Math.random() * 10),(int)(Math.random() * 10)},
                {(int)(Math.random() * 10),(int)(Math.random() * 10),(int)(Math.random() * 10)}
        };

        for (int[]linha : matriz){
            for (int coluna : linha){
                System.out.print(coluna + " ");
            }
            System.out.println();
        }

    }



}
