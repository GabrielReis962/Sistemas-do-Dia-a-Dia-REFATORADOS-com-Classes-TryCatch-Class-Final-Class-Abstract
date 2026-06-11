package Exercício_8_Sistema_de_Passagens_Aéreas_1;

import java.util.Locale;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("=== SISTEMA DE PASSAGENS AÉREAS ===");

            String nome;

            do {
                System.out.print("Nome do Passageiro: ");
                nome = sc.nextLine();

                if (!nome.matches("[a-zA-ZÀ-ÿ ]+")) {
                    System.out.println("Nome inválido! Digite apenas letras.");
                }

            } while (!nome.matches("[a-zA-ZÀ-ÿ ]+"));

            String voo;

            do {
                System.out.print("Número do Voo: ");
                voo = sc.nextLine();

                if (!voo.matches("\\d+")) {
                    System.out.println("Número do voo inválido! Digite apenas números.");
                }

            } while (!voo.matches("\\d+"));

            System.out.print("Preço Original: R$ ");
            double preco = sc.nextDouble();

            int opcao;

            do {
                System.out.println("\n1 - Classe Econômica");
                System.out.println("2 - Classe Executiva");
                System.out.print("Escolha: ");
                opcao = sc.nextInt();

                if (opcao != 1 && opcao != 2) {
                    System.out.println("Opção inválida!");
                }

            } while (opcao != 1 && opcao != 2);

            Passagem passagem;

            if (opcao == 1) {

                System.out.print("Deseja despachar mala? (true/false): ");
                boolean mala = sc.nextBoolean();

                passagem = new ClasseEconomica(
                        nome,
                        voo,
                        preco,
                        mala);

            } else {

                passagem = new ClasseExecutiva(
                        nome,
                        voo,
                        preco);
            }

            System.out.println("\n=== BILHETE DE EMBARQUE ===");
            System.out.println(passagem);

        } catch (InputMismatchException e) {

            System.out.println("Erro: Digite um valor válido.");

        } catch (Exception e) {

            System.out.println("Erro: " + e.getMessage());

        } finally {

            sc.close();
        }
    }
}

