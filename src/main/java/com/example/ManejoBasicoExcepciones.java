package com.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ManejoBasicoExcepciones {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ejemploTryCatchDivision();
        ejemploTryCatchInput(scanner);
        ejemploBloqueFinally();
        evitarCierrePrograma();

        scanner.close(); 
    }

    public static void ejemploTryCatchDivision() {

        try {
            int resultado = 10 / 0;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir por cero.");
        }

        System.out.println("El programa continúa...");
    }

    public static void ejemploTryCatchInput(Scanner scanner) {

        try {
            System.out.print("Ingrese un número: ");
            int numero = scanner.nextInt();
            System.out.println("Número ingresado: " + numero);
        } catch (InputMismatchException e) {
            System.out.println("Error: Debe ingresar un número entero.");
        }
    }

    public static void ejemploBloqueFinally() {

        try {
            System.out.println("Intentando dividir...");
            int resultado = 5 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Ocurrió un error.");
        } finally {
            System.out.println("Este bloque siempre se ejecuta.");
        }
    }

    public static void evitarCierrePrograma() {

        try {
            String texto = null;
            System.out.println(texto.length());
        } catch (NullPointerException e) {
            System.out.println("Error: El objeto es null.");
        }

        System.out.println("El programa no se detuvo.");
    }
}