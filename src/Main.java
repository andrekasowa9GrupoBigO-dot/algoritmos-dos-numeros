import java.util.Scanner;
import mdc.MaximoDivisorComum;
import euclides.AlgoritmoEuclides;
import primos.TestePrimalidade;
import primos.FactorizacaoInteiros;
import modular.Congruencia;
import modular.Fermat;
import modular.TeoremaChinesResto;
import euler.TotienteEuler;
import rsa.RSA;
public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int opcao;

        do {

            System.out.println("\n=================================");
            System.out.println(" ALGORITMOS DOS NÚMEROS ");
            System.out.println("=================================");

            System.out.println("1 - Máximo Divisor Comum");
            System.out.println("2 - Algoritmo de Euclides");
            System.out.println("3 - Teste de Primalidade");
            System.out.println("4 - Factorização de Inteiros");
            System.out.println("5 - Congruências");
            System.out.println("6 - Pequeno Teorema de Fermat");
            System.out.println("7 - Teorema Chinês do Resto");
            System.out.println("8 - Totiente de Euler");
            System.out.println("9 - Sistema RSA");
            System.out.println("0 - Sair");

            System.out.print("\nEscolha uma opção: ");
            opcao = entrada.nextInt();

            switch (opcao) {

                case 1:
                    int numero1, numero2, resultado;

                    System.out.print("Digite o primeiro número: ");
                    numero1 = entrada.nextInt();

                    System.out.print("Digite o segundo número: ");
                    numero2 = entrada.nextInt();

                    resultado = MaximoDivisorComum.calcularMDC(numero1, numero2);

                    System.out.println("O MDC é: " + resultado);
                    break;

                case 2:
                    int valor1, valor2, resultadoEuclides;

                    System.out.print("Digite o primeiro número: ");
                    valor1 = entrada.nextInt();

                    System.out.print("Digite o segundo número: ");
                    valor2 = entrada.nextInt();

                    resultadoEuclides = AlgoritmoEuclides.calcularMDC(valor1, valor2);

                    System.out.println("O MDC pelo Algoritmo de Euclides é: " + resultadoEuclides);
                    break;

                case 3:
                    int numeroPrimo;

                    System.out.print("Digite um número: ");
                    numeroPrimo = entrada.nextInt();

                    boolean resultadoPrimo = TestePrimalidade.verificarPrimo(numeroPrimo);

                    if (resultadoPrimo) {
                        System.out.println("O número é primo.");
                    } else {
                        System.out.println("O número não é primo.");
                    }
                    break;

                case 4:
                    int numeroFactorizacao;

                    System.out.print("Digite um número para factorizar: ");
                    numeroFactorizacao = entrada.nextInt();

                    FactorizacaoInteiros.factorizar(numeroFactorizacao);
                    break;

                case 5:
                    int a, b, modulo;

                    System.out.print("Digite o primeiro número: ");
                    a = entrada.nextInt();

                    System.out.print("Digite o segundo número: ");
                    b = entrada.nextInt();

                    System.out.print("Digite o módulo: ");
                    modulo = entrada.nextInt();

                    boolean resultadoCongruencia =
                            Congruencia.verificarCongruencia(a, b, modulo);

                    if (resultadoCongruencia) {

                        System.out.println("Os números são congruentes.");

                    } else {

                        System.out.println("Os números NÃO são congruentes.");
                    }
                    break;

                case 6:
                    int base, primo;

                    System.out.print("Digite o valor de a: ");
                    base = entrada.nextInt();

                    System.out.print("Digite o valor de p: ");
                    primo = entrada.nextInt();

                    boolean resultadoFermat =
                            Fermat.verificarFermat(base, primo);

                    if (resultadoFermat) {

                        System.out.println("O Pequeno Teorema de Fermat é verdadeiro.");

                    } else {

                        System.out.println("O Pequeno Teorema de Fermat não é verdadeiro.");
                    }
                    break;

                case 7:
                    int a1, m1, a2, m2;

                    System.out.print("Digite o primeiro resto: ");
                    a1 = entrada.nextInt();

                    System.out.print("Digite o primeiro módulo: ");
                    m1 = entrada.nextInt();

                    System.out.print("Digite o segundo resto: ");
                    a2 = entrada.nextInt();

                    System.out.print("Digite o segundo módulo: ");
                    m2 = entrada.nextInt();

                    int resultadoTCR =
                            TeoremaChinesResto.resolver(a1, m1, a2, m2);

                    System.out.println("A solução do sistema é: " + resultadoTCR);
                    break;

                case 8:
                    int numeroEuler;

                    System.out.print("Digite um número: ");
                    numeroEuler = entrada.nextInt();

                    int resultadoEuler =
                            TotienteEuler.calcularTotiente(numeroEuler);

                    System.out.println("O Totiente de Euler é: " + resultadoEuler);
                    break;

                case 9:
                    RSA.executarRSA();
                    break;

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");

            }

        } while (opcao != 0);

        entrada.close();
    }
}