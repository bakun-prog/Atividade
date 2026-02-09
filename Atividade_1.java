package org.exemplo;
import java.util.Scanner;

public class Atividade1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe o nome do sensor: ");
        String nomeSensor = scanner.nextLine();

        System.out.println("Informe o valor da medição: ");
        int valorLeitura = scanner.nextInt();

        System.out.println("Sensor " + nomeSensor + " registrado com o valor " + valorLeitura + ".");

        scanner.close();
    }
}