package com.example;

public class MetodosEstaticosSimples {

    public static void main(String[] args) {

        saludar();
        saludoPropio("emiliano");
        int resultado = suma(1, 8);
        System.out.println(resultado);
        double resul = mul(resultado, resultado);
        System.out.println(resul);

    }

    public static void saludar() {
        System.out.println("hola");
    }

    public static void saludoPropio(String nombre) {
        System.out.println("hola" + nombre);
    }

    public static int suma(int a, int b) {
        return a + b;
    }

    public static int mul(int a, int b) {
        return a * b;
    }

    public static double mul(double a, double b) {
        return a * b;
    }
}
