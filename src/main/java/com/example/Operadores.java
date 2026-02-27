package com.example;

public class Operadores {
    public static void main(String[] args) {
        int a = 12;
        int b = 2;

        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);
        System.out.println(++a);
        System.out.println(a++);
        System.out.println(--a);
        System.out.println(b--);
        System.out.println(b);

        int edad = 18;

        System.out.println(edad > 16);
        System.out.println(edad <= 16);
        System.out.println(edad != 16);

        boolean tieneLicencia = true;
        boolean esMayor = true;

        System.out.println(tieneLicencia && esMayor); 

        int numero = 10;
        numero += 5;
        System.out.println(numero);

        String resultado = (edad >= 18) ? "mayor" : "menor";
        System.out.println(resultado);

    }
}
