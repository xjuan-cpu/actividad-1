// desarrollar un programa que lea y determine si un numero es par o impar

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    long numero;

    System.out.println("Señor usuario, por favor ingrese un número: ");
    numero = scanner.nextLong();
    if (numero % 2 == 0) {
        System.out.printf("El número ingresado es par");
    }
    else {
        System.out.printf("El número ingresado es impar");
    }
    }
}