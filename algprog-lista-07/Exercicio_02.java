import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio_02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> perguntas = new ArrayList<>();

        perguntas.add("Telefonou para a vítima? (1-Sim / 0-Não): ");
        perguntas.add("Esteve no local do crime? (1-Sim / 0-Não): ");
        perguntas.add("Mora perto da vítima? (1-Sim / 0-Não): ");
        perguntas.add("Devia para a vítima? (1-Sim / 0-Não): ");
        perguntas.add("Já trabalhou com a vítima? (1-Sim / 0-Não): ");

        int respostasPositivas = 0;

        for (int i = 0; i < perguntas.size(); i++) {
            System.out.print(perguntas.get(i));
            int resposta = teclado.nextInt();
            if (resposta == 1) {
                respostasPositivas++;
            }
        }

        System.out.println("\n-----------------------------");
        System.out.print("Classificação da participação: ");

        if (respostasPositivas == 2) {
            System.out.println("Suspeita");
        } else if (respostasPositivas == 3 || respostasPositivas == 4) {
            System.out.println("Cúmplice");
        } else if (respostasPositivas == 5) {
            System.out.println("Assassino");
        } else {
            System.out.println("Inocente");
        }

        teclado.close();
    }
}