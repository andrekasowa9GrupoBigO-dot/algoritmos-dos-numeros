package primos;

public class FactorizacaoInteiros {

    public static void factorizar(int numero) {

        System.out.println("Factores primos de " + numero + ":");

        int divisor = 2;

        while (numero > 1) {

            if (numero % divisor == 0) {

                System.out.print(divisor + " ");

                numero = numero / divisor;

            } else {

                divisor++;
            }
        }

        System.out.println();
    }
}