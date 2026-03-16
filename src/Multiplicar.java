// Crear tabla de multplicar de un numero ingresado

import java.util.Scanner;

public class Multiplicar {
    public static void main (String[] args) {
        Scanner scaner = new Scanner(System.in);

        long valor;

        System.out.printf("Ingrese un número: ");
        valor = scaner.nextLong();
        for (long i = 1; i <= 100; i++) {
            System.out.println(valor + "* " + i + "= " + valor * i);
        }
    }
}
