import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio_04 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<Integer> contadores = new ArrayList<>();

        for (int i = 0; i < 9; i++) {
            contadores.add(0);
        }

        double vendasBrutas = 0;
        while (vendasBrutas != -1) {
            System.out.print("Digite o valor das vendas brutas do vendedor (ou -1 para sair): ");
            vendasBrutas = teclado.nextDouble();

            if (vendasBrutas != -1) {
                double salarioFinal = 200 + (vendasBrutas * 0.09);
                int indice = (int) (salarioFinal / 100) - 2;

                if (indice > 8) {
                    indice = 8;
                }
                if (indice < 0) {
                    indice = 0;
                }

                int valorAtual = contadores.get(indice);
                contadores.set(indice, valorAtual + 1);
            }
        }

        System.out.println("\nQuantidade de vendedores por intervalo de salário:");
        System.out.println("$200 - $299: " + contadores.get(0));
        System.out.println("$300 - $399: " + contadores.get(1));
        System.out.println("$400 - $499: " + contadores.get(2));
        System.out.println("$500 - $599: " + contadores.get(3));
        System.out.println("$600 - $699: " + contadores.get(4));
        System.out.println("$700 - $799: " + contadores.get(5));
        System.out.println("$800 - $899: " + contadores.get(6));
        System.out.println("$900 - $999: " + contadores.get(7));
        System.out.println("$1000 em diante: " + contadores.get(8));

        teclado.close();
    }
}