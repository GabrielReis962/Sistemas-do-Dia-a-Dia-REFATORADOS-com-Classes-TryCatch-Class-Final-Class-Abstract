package Sistema_de_Reserva_de_Hotel_1;

import java.util.Scanner;
import java.util.ArrayList;


public class ex_001 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            ArrayList<Quarto> quartos = new ArrayList<>();

            quartos.add(new Quarto(101, 200));
            quartos.add(new Quarto(102, 300));
            quartos.add(new Quarto(103, 450));

            System.out.println("===== RESERVA DE HOTEL =====");

            String cidade;

            do {
                System.out.print("Cidade: ");
                cidade = sc.nextLine();

                if (cidade.matches(".*\\d.*")) {
                    System.out.println("Erro: Digite apenas letras.");
                }

            } while (cidade.matches(".*\\d.*"));

            String checkIn;

            do {

                System.out.print("Check-in (dd/MM/yyyy): ");
                checkIn = sc.nextLine();

                if (!checkIn.matches("\\d{2}/\\d{2}/\\d{4}")) {
                    System.out.println("Erro: Digite a data no formato dd/MM/yyyy.");
                }

            } while (!checkIn.matches("\\d{2}/\\d{2}/\\d{4}"));

            String checkOut;

            do {

                System.out.print("Check-out (dd/MM/yyyy): ");
                checkOut = sc.nextLine();

                if (!checkOut.matches("\\d{2}/\\d{2}/\\d{4}")) {
                    System.out.println("Erro: Digite a data no formato dd/MM/yyyy.");
                }

            } while (!checkOut.matches("\\d{2}/\\d{2}/\\d{4}"));

            int hospedes;

            do {

                System.out.print("Quantidade de hóspedes: ");
                hospedes = sc.nextInt();

                if (hospedes <= 0) {
                    System.out.println("Erro: Quantidade inválida.");
                }

            } while (hospedes <= 0);

            if (quartos.isEmpty()) {
                System.out.println("Nenhum quarto disponível.");
                return;
            }

            System.out.println("\nQuartos disponíveis:");

            for (int i = 0; i < quartos.size(); i++) {

                System.out.println((i + 1) + " - Quarto "
                        + quartos.get(i).getNumero()
                        + " | R$ "
                        + quartos.get(i).getValorDiaria());
            }

            int escolha;

            do {

                System.out.print("Escolha o quarto: ");
                escolha = sc.nextInt();

                if (escolha < 1 || escolha > quartos.size()) {
                    System.out.println("Erro: Escolha um quarto válido.");
                }

            } while (escolha < 1 || escolha > quartos.size());

            int diarias;

            do {

                System.out.print("Quantidade de diárias: ");
                diarias = sc.nextInt();

                if (diarias <= 0) {
                    System.out.println("Erro: Digite uma quantidade válida.");
                }

            } while (diarias <= 0);

            Quarto quarto = quartos.get(escolha - 1);

            double total = diarias * quarto.getValorDiaria();

            if (diarias > 5) {
                total *= 0.90;
                System.out.println("Desconto de 10% aplicado.");
            }

            System.out.println("Valor total: R$ " + total);

            int opcaoPagamento;

            do {

                System.out.println("\nForma de pagamento:");
                System.out.println("1 - PIX");
                System.out.println("2 - CARTAO");
                System.out.print("Escolha: ");

                opcaoPagamento = sc.nextInt();

                if (opcaoPagamento < 1 || opcaoPagamento > 2) {
                    System.out.println("Erro: Digite apenas 1 ou 2.");
                }

            } while (opcaoPagamento < 1 || opcaoPagamento > 2);

            FormaPagamento forma;

            if (opcaoPagamento == 1) {
                forma = FormaPagamento.PIX;
            } else {
                forma = FormaPagamento.CARTAO;
            }

            int opcaoStatus;

            do {

                System.out.println("\nPagamento aprovado?");
                System.out.println("1 - SIM");
                System.out.println("2 - NAO");
                System.out.print("Escolha: ");

                opcaoStatus = sc.nextInt();

                if (opcaoStatus < 1 || opcaoStatus > 2) {
                    System.out.println("Erro: Digite apenas 1 ou 2.");
                }

            } while (opcaoStatus < 1 || opcaoStatus > 2);

            StatusPagamento status;

            if (opcaoStatus == 1) {
                status = StatusPagamento.SIM;
            } else {
                status = StatusPagamento.NAO;
            }

            Reserva reserva = new Reserva(
                    cidade,
                    checkIn,
                    checkOut,
                    hospedes,
                    forma,
                    status,
                    total
            );

            System.out.println();

            reserva.confirmarReserva();

        } catch (Exception e) {

            System.out.println("Erro: Entrada inválida.");

        } finally {

            sc.close();
        }
    }
}