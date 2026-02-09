package org.exemplo;
import java.util.Scanner;

public class Atividade4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] historico = new int[4];
        int indice = 0;

        while (indice < historico.length) {
            int estado;
            while (true) {
                System.out.println("Digite o estado da máquina (0 = parada, 1 = operando): ");
                estado = scanner.nextInt();

                if (estado == 0 || estado == 1) {
                    break;
                }
                System.out.println("Valor inválido! Tente novamente.");
            }
            historico[indice] = estado;
            indice++;
        }

        int contagemOperacao = 0;
        indice = 0;
        while (indice < historico.length) {
            if (historico[indice] == 1) {
                contagemOperacao++;
            }
            indice++;
        }

        System.out.println("A máquina esteve em operação " + contagemOperacao + " vezes.");
        scanner.close();
    }
}
