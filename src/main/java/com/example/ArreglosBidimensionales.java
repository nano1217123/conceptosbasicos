package com.example;

public class ArreglosBidimensionales {

    public static void main(String[] args) {
        int[][] matriz = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.print(matriz[i][j]);
            }
            System.out.println();
        }

        int suma = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                suma += matriz[i][j];
            }
        }
        System.out.println("suma de la matriz: " + suma);

        int[][] matriz2 = {
                { 1, 2, 3 },
                { 4, 5, 6 }
        };

        for (int i = 0; i < matriz2.length; i++) {
            for (int j = 0; j <= matriz2.length; j++) {
                System.out.print(matriz2[i][j]);
            }
            System.out.println();
        }

    }

    public static void recibeMatriz(int[][] matriz) {
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                suma += matriz[i][j];
            }
        }
        System.out.println("la suma de la matriz es: " + suma);
    }
}
