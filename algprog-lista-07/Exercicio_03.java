import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio_03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<Double> notas = new ArrayList<>();

        double notaDigitada = 0;
        while (notaDigitada != -1) {
            System.out.print("Digite uma nota (ou -1 para encerrar): ");
            notaDigitada = teclado.nextDouble();
            if (notaDigitada != -1) {
                notas.add(notaDigitada);
            }
        }

        int quantidade = notas.size();
        System.out.println("\nQuantidade de valores lidos: " + quantidade);

        System.out.print("Valores na ordem informada: ");
        for (int i = 0; i < quantidade; i++) {
            System.out.print(notas.get(i) + "  ");
        }
        System.out.println();

        System.out.println("Valores na ordem inversa:");
        for (int i = quantidade - 1; i >= 0; i--) {
            System.out.println(notas.get(i));
        }

        double soma = 0;
        for (int i = 0; i < quantidade; i++) {
            soma += notas.get(i);
        }
        System.out.println("Soma dos valores: " + soma);

        double media = quantidade > 0 ? soma / quantidade : 0;
        System.out.printf("Média dos valores: %.2f\n", media);

        int acimaDaMedia = 0;
        int abaixoDeSete = 0;
        for (int i = 0; i < quantidade; i++) {
            if (notas.get(i) > media) {
                acimaDaMedia++;
            }
            if (notas.get(i) < 7) {
                abaixoDeSete++;
            }
        }

        System.out.println("Quantidade de valores acima da média: " + acimaDaMedia);
        System.out.println("Quantidade de valores abaixo de sete: " + abaixoDeSete);
        System.out.println("Programa de notas finalizado com sucesso!");

        teclado.close();
    }
}