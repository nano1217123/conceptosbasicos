package com.example;

public class EstructurasCondicionales {

    public static void main(String[] args) {
        int edad = 20;

        if (edad >= 18) {
            System.out.println("eres mayor de edad y tu edad es de: " + edad + " años");
        }

        if (edad >= 18) {
            System.out.println("eres mayor de edad y tu edad es de: " + edad + " años");
        } else {
            System.out.println("eres menor de edad y tu edad es de: " + edad + " años");
        }

        if (edad < 18 && edad > 0) {
            System.out.println("eres menor de edad y tu edad es de: " + edad + " años");
        } else if (edad >= 18 && edad < 100) {
            System.out.println("eres mayor de edad y tu edad es de: " + edad + " años");
        } else {
            System.out.println("parece que no tienes edad..");
        }

        int dia = 2;
        switch (dia) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("dia laboral");
                break;
            case 6:
            case 7:
                System.out.println("dia no laboral");
                break;
            default:
                System.out.println("dia incorrecto");
                break;
        }
    }
}
