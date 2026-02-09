public class Atividade5 {
    public static void main(String[] args) {
        double valorBruto = 512;
        double resultadoFinal = converterParaEscala100(valorBruto);
        System.out.println("O valor na escala de 0 a 100% é: " + resultadoFinal);
    }

    public static double converterParaEscala100(double valor) {
        if (valor < 0 || valor > 1023) {
            throw new IllegalArgumentException("O valor deve estar entre 0 e 1023.");
        }
        return (valor / 1023.0) * 100;
    }
}
