import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random dice = new Random();
        int aux;
        int[] num = new int[50];
        for (int i = 0; i < num.length; i++) {
            num[i] = dice.nextInt(1000);
        }
        for (int ints : num) {
            System.out.print(ints + " ");
        }
        System.out.println();
        for (int i = 0; i < num.length; i++) {
            for (int j = i; j < num.length; j++) {
                if (num[i] > num[j]) {
                    aux = num[i];
                    num[i] = num[j];
                    num[j] = aux;
                }
            }
        }
        System.out.println();
        for (int ints : num) {
            System.out.print(ints + " ");
        }
        System.out.println();
        System.out.println();
        int[][] primitiva = new int[4][4];
        for (int i = 0; i < primitiva.length; i++) {
            for (int j = 0; j < primitiva[i].length; j++) {
                primitiva[i][j] = dice.nextInt(1000);
                System.out.print(primitiva[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
        int numK;
        for (int i = 0; i < primitiva.length; i++) {
            for (int l = i; l < primitiva.length; l++) {
                for (int j = 0; j < primitiva[i].length; j++) {
                    if (i == l) {
                        numK = j;
                    } else {
                        numK = 0;
                    }
                    for (int k = numK; k < primitiva[l].length; k++) {
                        if (primitiva[i][j] > primitiva[l][k]) {
                            aux = primitiva[i][j];
                            primitiva[i][j] = primitiva[l][k];
                            primitiva[l][k] = aux;
                        }
                    }
                }
            }
        }
        System.out.println();
        for (int[] ints : primitiva) {
            for (int nInts : ints) {
                System.out.print(nInts + " ");
            }
            System.out.println();
        }
    }
}