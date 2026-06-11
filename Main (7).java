package Exercício_7_Sistema_de_Contas_de_Usuário_refector_1;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("=== STREAMING ===");

            String nome;

            do {
                System.out.print("Nome: ");
                nome = sc.nextLine();

                if (!nome.matches("[a-zA-ZÀ-ÿ ]+")) {
                    System.out.println("Nome inválido! Digite apenas letras.");
                }

            } while (!nome.matches("[a-zA-ZÀ-ÿ ]+"));

            String email;

            do {
                System.out.print("Email: ");
                email = sc.nextLine();

                if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                    System.out.println("Email inválido! Exemplo: usuario@email.com");
                }

            } while (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"));

            int opcao;

            do {
                System.out.println("\n1 - Plano Padrão");
                System.out.println("2 - Plano Premium");
                System.out.print("Escolha: ");

                opcao = sc.nextInt();

                if (opcao != 1 && opcao != 2) {
                    System.out.println("Opção inválida!");
                }

            } while (opcao != 1 && opcao != 2);

            ContaStreaming conta;

            if (opcao == 1) {
                conta = new PlanoPadrao(nome, email);
            } else {
                conta = new PlanoPremium(nome, email);
            }

            System.out.println("\n=== RECIBO ===");
            System.out.println(conta);

        } catch (InputMismatchException e) {
            System.out.println("Erro: Digite apenas números na opção do plano.");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}

