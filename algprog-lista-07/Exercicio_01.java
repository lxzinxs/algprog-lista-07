import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio_01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<Double> temperaturas = new ArrayList<>();
        ArrayList<String> meses = new ArrayList<>();

        meses.add("Janeiro");
        meses.add("Fevereiro");
        meses.add("Março");
        meses.add("Abril");
        meses.add("Maio");
        meses.add("Junho");
        meses.add("Julho");
        meses.add("Agosto");
        meses.add("Setembro");
        meses.add("Outubro");
        meses.add("Novembro");
        meses.add("Dezembro");

        double soma = 0;
        for (int i = 0; i < 12; i++) {
            System.out.print("Digite a temperatura média de " + meses.get(i) + ": ");
            double temp = teclado.nextDouble();
            temperaturas.add(temp);
            soma += temp;
        }

        double mediaAnual = soma / 12;
        System.out.printf("\nMédia anual das temperaturas: %.1f°C\n", mediaAnual);
        System.out.println("Meses com temperaturas acima da média:");

        for (int i = 0; i < 12; i++) {
            if (temperaturas.get(i) > mediaAnual) {
                System.out.println((i + 1) + " - " + meses.get(i) + ": " + temperaturas.get(i) + "°C");
            }
        }

        teclado.close();
    }
}