package org.exemplo;
import java.util.Scanner;

public class Atividade3 {
    public static void main(String[] args) {
        int totalProduzido = 0;
        int producao1 = 0, producao2 = 0, producao3 = 0, producao4 = 0, producao5 = 0;

        while (totalProduzido == 0) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("\nInforme a produção da 1ª hora: ");
            producao1 = scanner.nextInt();
            System.out.println("Informe a produção da 2ª hora: ");
            producao2 = scanner.nextInt();
            System.out.println("Informe a produção da 3ª hora: ");
            producao3 = scanner.nextInt();
            System.out.println("Informe a produção da 4ª hora: ");
            producao4 = scanner.nextInt();
            System.out.println("Informe a produção da 5ª hora: ");
            producao5 = scanner.nextInt();

            totalProduzido = producao1 + producao2 + producao3 + producao4 + producao5;
            break;
        }

        int totalPeças = producao1 + producao2 + producao3 + producao4 + producao5;
        System.out.println("\nTotal de peças produzidas nas últimas 5 horas: " + totalPeças + ".");

        double media = (double) totalPeças / 5;
        System.out.println("\nMédia de produção por hora: " + media + ".");
    }
}
