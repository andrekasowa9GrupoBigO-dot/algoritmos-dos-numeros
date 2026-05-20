package modular;

public class Fermat {

    public static boolean verificarFermat(int a, int p) {


        if (p <= 1) {
            return false;
        }


        long resultado = 1;

        for (int i = 0; i < p - 1; i++) {
            resultado = resultado * a;
        }


        resultado = resultado % p;


        return resultado == 1;
    }
}