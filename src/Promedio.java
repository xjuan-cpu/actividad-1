// calcular promedio de 3 notas ingresadas

import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double nota1, nota2, nota3, promedio ;

        System.out.println("ingresar la primera nota: ");
        nota1 = scanner.nextDouble();
        System.out.println("ingresar la segunda nota: ");
        nota2 = scanner.nextDouble();
        System.out.println("ingresar la tercera nota: ");
        nota3 = scanner.nextDouble();

        promedio = (nota1 + nota2 + nota3)/3;

        if (promedio == 5) {
            System.out.printf("Excelente");
        }
        else if (promedio >= 4 && promedio < 5) {
            System.out.printf("Sobresaliente");
        }
        else if (3 < promedio &&  promedio < 4) {
            System.out.printf("Aceptable");
        }
        else {
            System.out.printf("Insuficiente");
        }
    }
}
