package org.exemplo;

public class Atividade2 {
    public static void main(String[] args) {
        int nivelTanque = 89; // Simulando o valor lido

        if (nivelTanque >= 90) {
            System.out.println("\nALERTA! O nível está muito alto, pode transbordar! Acione a válvula de escoamento 😢");
        } else if (nivelTanque < 10) {
            System.out.println("\nALERTA! O nível está muito baixo! Reabasteça o tanque 🛢️");
        } else {
            System.out.println("\nSistema estável 😊");
        }
    }
}