package com.example;

public class EstructurasDeRepeticion {
    public static void main(String[] args) {

        int i = 0;

        while (i <= 10) {
            System.out.println(i);
            i++;
        }

        do {
            System.out.println(i);
            i++;
        } while (i <= 5);

        for (int j = 1; j <= 10; j++) {
            System.out.println(j);
        }

        for (int k = 1; k <= 3; k++) {
            for (int t = 1; t <= 2; t++) {
                System.out.println("k:" + k + "t:" + t);
            }
        }

        for (int l = 0; l <= 10; l++) {
            if (l > 6) {
                break;
            }
            System.out.println(l);
        }

        for (int g = 0; g <= 10; g++) {
            if (g == 6) {
                continue;
            }
            System.out.println(g);
        }

        int n = 1;

        while (n <= 10) {
            System.out.println(n);
            n++;
        }


        for (int j = 2; j <= 20; j++) {
            if (j % 3 == 0) {
                continue;
            }
            System.out.println(j);
        }

        for (int r = 1; r < 4; r++) {
           for (int j = 1; j <= r; j++) {
            System.out.print("*");
           }
           System.out.println();
        }
    }

}
