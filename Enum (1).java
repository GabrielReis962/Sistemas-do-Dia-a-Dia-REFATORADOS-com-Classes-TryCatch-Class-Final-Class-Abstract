package Sistema_de_Controle_de_Estacionamento_refector_1;

import java.util.Scanner;

public class ex_001 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("=== SISTEMA DE CONTROLE DE ESTACIONAMENTO ===");

            String placa;

            do {
                System.out.print("Placa do veículo: ");
                placa = sc.nextLine().toUpperCase();

                if (!placa.matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}")) {
                    System.out.println("Erro: Placa inválida.");
                }

            } while (!placa.matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}"));

            int opVeiculo;

            do {

                System.out.println("\nTipo de veículo:");
                System.out.println("1 - CARRO");
                System.out.println("2 - MOTO");
                System.out.println("3 - CAMINHONETE");
                System.out.print("Escolha: ");

                opVeiculo = sc.nextInt();

                if (opVeiculo < 1 || opVeiculo > 3) {
                    System.out.println("Erro: Digite apenas 1, 2 ou 3.");
                }

            } while (opVeiculo < 1 || opVeiculo > 3);

            TipoVeiculo tipoVeiculo;

            if (opVeiculo == 1) {
                tipoVeiculo = TipoVeiculo.CARRO;
            } else if (opVeiculo == 2) {
                tipoVeiculo = TipoVeiculo.MOTO;
            } else {
                tipoVeiculo = TipoVeiculo.CAMINHONETE;
            }

            Estacionamento estacionamento =
                    new Estacionamento(placa, tipoVeiculo);

            int opVaga;

            do {

                System.out.println("\nStatus das vagas:");
                System.out.println("1 - DISPONIVEL");
                System.out.println("2 - LOTADO");
                System.out.println("3 - MANUTENCAO");
                System.out.print("Escolha: ");

                opVaga = sc.nextInt();

                if (opVaga < 1 || opVaga > 3) {
                    System.out.println("Erro: Digite apenas 1, 2 ou 3.");
                }

            } while (opVaga < 1 || opVaga > 3);

            if (opVaga == 1) {
                estacionamento.setStatusVaga(StatusVaga.DISPONIVEL);
            } else if (opVaga == 2) {
                estacionamento.setStatusVaga(StatusVaga.LOTADO);
            } else {
                estacionamento.setStatusVaga(StatusVaga.MANUTENCAO);
            }

            if (estacionamento.getStatusVaga() == StatusVaga.LOTADO) {
                System.out.println("Estacionamento lotado.");
                return;
            }

            if (estacionamento.getStatusVaga() == StatusVaga.MANUTENCAO) {
                System.out.println("Vagas indisponíveis.");
                return;
            }

            System.out.println("\nEntrada registrada.");
            System.out.println("Placa: " + estacionamento.getPlaca());
            System.out.println("Tipo: " + estacionamento.getTipoVeiculo());

            int horas;

            do {
                System.out.print("\nHoras estacionado: ");
                horas = sc.nextInt();

                if (horas <= 0) {
                    System.out.println("Erro: Digite um número maior que zero.");
                }

            } while (horas <= 0);

            estacionamento.setHorasEstacionado(horas);

            estacionamento.calcularValor();

            System.out.printf("Valor a pagar: R$ %.2f%n",
                    estacionamento.getValorTotal());

            int opPagamento;

            do {

                System.out.println("\nStatus do pagamento:");
                System.out.println("1 - APROVADO");
                System.out.println("2 - RECUSADO");
                System.out.println("3 - PENDENTE");
                System.out.print("Escolha: ");

                opPagamento = sc.nextInt();

                if (opPagamento < 1 || opPagamento > 3) {
                    System.out.println("Erro: Digite apenas 1, 2 ou 3.");
                }

            } while (opPagamento < 1 || opPagamento > 3);

            if (opPagamento == 1) {
                estacionamento.setStatusPagamento(StatusPagamento.APROVADO);
            } else if (opPagamento == 2) {
                estacionamento.setStatusPagamento(StatusPagamento.RECUSADO);
            } else {
                estacionamento.setStatusPagamento(StatusPagamento.PENDENTE);
            }

            System.out.println();

            estacionamento.finalizarSaida();

        } catch (Exception e) {

            System.out.println("Erro: Entrada inválida.");

        } finally {

            sc.close();
        }
    }
}
