package rsa;

import java.util.Scanner;

public class RSA {

    public static int calcularMDC(int a, int b) {

        while (b != 0) {

            int resto = a % b;

            a = b;
            b = resto;
        }

        return a;
    }


    public static long potenciaModular(long base, long expoente, long modulo) {

        long resultado = 1;

        base = base % modulo;

        while (expoente > 0) {

            if (expoente % 2 == 1) {
                resultado = (resultado * base) % modulo;
            }

            expoente = expoente / 2;

            base = (base * base) % modulo;
        }

        return resultado;
    }


    public static int calcularD(int e, int phi) {

        int d = 1;

        while ((d * e) % phi != 1) {
            d++;
        }

        return d;
    }

    public static boolean primo(int numero) {

        if (numero <= 1) {
            return false;
        }

        for (int i = 2; i < numero; i++) {

            if (numero % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void executarRSA() {

        Scanner entrada = new Scanner(System.in);

        int p, q;

        System.out.println("\n=========== RSA AVANÇADO ===========");


        do {

            System.out.print("Digite um número primo p: ");
            p = entrada.nextInt();

            if (!primo(p)) {
                System.out.println("Número inválido. Deve ser primo.");
            }

        } while (!primo(p));


        do {

            System.out.print("Digite um número primo q: ");
            q = entrada.nextInt();

            if (!primo(q)) {
                System.out.println("Número inválido. Deve ser primo.");
            }

        } while (!primo(q));


        int n = p * q;


        int phi = (p - 1) * (q - 1);


        int e = 2;

        while (calcularMDC(e, phi) != 1) {
            e++;
        }


        int d = calcularD(e, phi);


        System.out.print("Digite a mensagem numérica: ");
        int mensagem = entrada.nextInt();


        long cifra = potenciaModular(mensagem, e, n);


        long decifrada = potenciaModular(cifra, d, n);


        System.out.println("\n=========== RESULTADOS RSA ===========");

        System.out.println("p = " + p);
        System.out.println("q = " + q);

        System.out.println("n = " + n);

        System.out.println("φ(n) = " + phi);

        System.out.println("Chave pública (e,n) = (" + e + "," + n + ")");

        System.out.println("Chave privada (d,n) = (" + d + "," + n + ")");

        System.out.println("Mensagem original = " + mensagem);

        System.out.println("Mensagem cifrada = " + cifra);

        System.out.println("Mensagem decifrada = " + decifrada);

        System.out.println("====================================");
    }
}