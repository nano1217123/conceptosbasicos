package com.example;

public class ArreglosUnidimensionales {
    public static void main(String[] args) {
        int[] numeros = { 10, 20, 30, 40 };

        int[] enteros = { 9, 12, 14, 16 };
        System.out.println(enteros.length);

        for (int i = 0; i < enteros.length; i++) {
            System.out.println(enteros[i]);
        }

        for (int i : enteros) {
            System.out.println(i);
        }

        System.out.println(numeros.length);
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }

        for (int i : numeros) {
            System.out.println(i);
        }

        System.out.println("array de numeros ejercicio 1");
        mostrarArray(numeros);
        
        
        System.out.println("array de numeros enteros ejercicio 2");
        recibeArray(enteros);

        System.out.println("array creado apartir de return");
        mostrarArray(crearArray());
    }

    public static void mostrarArray(int[] numero) {
        for (int i : numero) {
            System.out.println(i);
        }
    }

    public static int[] crearArray() {
        return new int[] { 1, 2, 3 };
    }

    public static void recibeArray(int[] entero) {
        int suma = 0;
        for (int i : entero) {
            suma += i;
        }
        System.out.println(suma);
    }
}
