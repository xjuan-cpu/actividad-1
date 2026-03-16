import java.util.Scanner;

public class Salario {

    public static void main (String[] args) {
        total();
    }

    public static void total() {
        double total, salario, salud, pension, devengado, auxilioTransporte;

        // salario: 1.750.905
        // auxilio transorte: 249.000

        Scanner scaner = new Scanner(System.in);
        System.out.printf("Ingrese por favor su salario mensual: ");
        salario = scaner.nextDouble();
            if (salario < 3501810) {
                devengado = salario + 249000;
                salud = devengado * 0.04;
                pension = devengado * 0.04;
                total = devengado - salud - pension;
            }
            else {
                devengado = salario;
                salud = devengado - (devengado * 0.04);
                pension = devengado - (devengado * 0.04);
                total = devengado - salud - pension;
            }
        System.out.printf("Señor usuario, el total a pagar es de : " + total);

    }
}
