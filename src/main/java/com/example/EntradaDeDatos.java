package com.example;

import java.util.Scanner;

public class EntradaDeDatos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ingrese su edad");
        int edad = sc.nextInt();
        System.out.println("ingrese su altura");
        double altura = sc.nextDouble();
        System.out.println("ingrese su nombre");
        sc.nextLine();
        String nombre = sc.nextLine();
        System.out.println("ingrese sus apellidos");
        String apellidos = sc.nextLine();

        System.out.println("Edad: " + edad);
        System.out.println("Altura: " + altura);
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellidos: " + apellidos);
        sc.close();
    }

}