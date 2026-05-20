package modular;

public class Congruencia {

    public static boolean verificarCongruencia(int a, int b, int modulo) {

        if ((a - b) % modulo == 0) {
            return true;
        } else {
            return false;
        }
    }
}