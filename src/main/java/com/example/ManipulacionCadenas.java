package com.example;

public class ManipulacionCadenas {
    public static void main(String[] args) {
        demostrarConcatenacion();
        demostrarMetodosUtiles();
        demostrarInmutabilidad();
        usarStringBuilder();
    }

    public static void demostrarConcatenacion() {
        String nombre = "Emiliano";
        String saludo1 = "Hola" + nombre;
        String saludo2 = "Hola".concat(nombre);

        System.out.println(saludo1);
        System.out.println(saludo2);
    }

    public static void demostrarMetodosUtiles() {
        String texto = "Practicas en java";

        System.out.println("length" + texto.length());
        System.out.println("charAt(2)" + texto.charAt(2));
        System.out.println("substring(1, 7)" + texto.substring(1, 7));
        System.out.println(".toUpperCase()".concat(texto.toUpperCase()));
        System.out.println("toLowerCase()".concat(texto.toLowerCase()));
        System.out.println("trim ".concat(texto.trim()));

        String palabra = "java";

        System.out.println("equals: " + palabra.equals("java"));
        System.out.println("equalsIgnoreCase: " + palabra.equalsIgnoreCase("java"));
        System.out.println("contains: " + texto.contains("Java"));
        System.out.println("startsWith: " + palabra.startsWith("Ja"));
        System.out.println("endsWith: " + palabra.endsWith("va"));
    }

    public static void demostrarInmutabilidad() {
        String texto = "Hola";
        texto.toUpperCase();

        System.out.println(texto);

        texto.toUpperCase();
        System.out.println(texto);
    }

    public static void usarStringBuilder() {

        StringBuilder sb = new StringBuilder();

        sb.append("Hola ");
        sb.append("Mundo ");
        sb.append("2026");

        System.out.println(sb.toString());
    }
}
