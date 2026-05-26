package com;
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) throws Exception {

        new ProcessBuilder("bash", "-c", "clear").inheritIO().start().waitFor();

        
        boolean continuar = true;
        while (continuar == true){

            Scanner scanner = new Scanner(System.in);
            Operacoes operacoes = new Operacoes();

            System.out.println("Digite o primeiro número: ");
            double numero1 = scanner.nextDouble();

            System.out.println("Digite o segundo número: ");
            double numero2 = scanner.nextDouble();

            System.out.println("Escolha uma operação(+, -, *, /): ");
            String opcao = scanner.next();

            double resultado;

            switch (opcao) {
                case "+":
                    resultado = operacoes.soma(numero1, numero2);
                    break;
                case "-":
                    resultado = operacoes.subtracao(numero1, numero2);
                    break;
                case "*":
                    resultado = operacoes.multiplicacao(numero1, numero2);
                    break;
                case "/":
                    resultado = operacoes.divisao(numero1, numero2);
                    break;
                default:
                    System.out.println("Operação inválida!");
                    return;
            }

            System.out.println("\nResultado: " + resultado);

            System.out.println("\nDeseja fazer outro calculo(y/n)? ");
            String opcaoyn = scanner.next();
            if (opcaoyn.equals("n")){
                continuar = false;
            } else {
                System.out.println("\nPressione ENTER para continuar...");
                System.in.read();
                new ProcessBuilder("bash", "-c", "clear").inheritIO().start().waitFor();
            }
        }
    }
}