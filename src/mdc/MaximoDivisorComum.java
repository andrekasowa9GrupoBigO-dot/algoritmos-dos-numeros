package mdc;

public class MaximoDivisorComum {

    public static int calcularMDC(int a, int b) {

        int menor;
        int mdc = 1;


        if (a < b) {
            menor = a;
        } else {
            menor = b;
        }


        for (int i = 1; i <= menor; i++) {

            if (a % i == 0 && b % i == 0) {
                mdc = i;
            }
        }

        return mdc;
    }
}