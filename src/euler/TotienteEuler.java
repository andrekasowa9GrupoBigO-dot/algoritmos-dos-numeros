package euler;

public class TotienteEuler {


    public static int calcularMDC(int a, int b) {

        while (b != 0) {

            int resto = a % b;

            a = b;
            b = resto;
        }

        return a;
    }


    public static int calcularTotiente(int n) {

        int contador = 0;

        for (int i = 1; i < n; i++) {

            if (calcularMDC(i, n) == 1) {
                contador++;
            }
        }

        return contador;
    }
}