package SistemaDelivery;

import java.util.Scanner;

public class ex_001 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("=== CADASTRO ===");

            String emailCadastro;

            do {
                System.out.print("Crie um e-mail: ");
                emailCadastro = sc.nextLine();

                if (!emailCadastro.contains("@")) {
                    System.out.println("E-mail inválido.");
                }

            } while (!emailCadastro.contains("@"));

            String senhaCadastro;

            do {
                System.out.print("Crie uma senha: ");
                senhaCadastro = sc.nextLine();

                if (senhaCadastro.length() < 4) {
                    System.out.println("A senha deve ter pelo menos 4 caracteres.");
                }

            } while (senhaCadastro.length() < 4);

            Cliente cliente = new Cliente(emailCadastro, senhaCadastro);

            System.out.println("\n=== LOGIN ===");

            System.out.print("E-mail: ");
            String email = sc.nextLine();

            System.out.print("Senha: ");
            String senha = sc.nextLine();

            if (!cliente.validarLogin(email, senha)) {
                System.out.println("Usuário ou senha inválidos.");
                return;
            }

            System.out.println("\n=== CARDÁPIO ===");
            System.out.println("1 - Pizza ........ R$40");
            System.out.println("2 - Hambúrguer ... R$25");
            System.out.println("3 - Refrigerante . R$8");

            double valorPedido = 0;

            System.out.print("\nQuantos produtos deseja comprar? ");
            int quantidade = sc.nextInt();

            for (int i = 1; i <= quantidade; i++) {

                int produto;

                do {

                    System.out.print("Produto " + i + ": ");
                    produto = sc.nextInt();

                    if (produto < 1 || produto > 3) {
                        System.out.println("Erro: Digite apenas 1, 2 ou 3.");
                    }

                } while (produto < 1 || produto > 3);

                switch (produto) {

                    case 1:
                        valorPedido += 40;
                        break;

                    case 2:
                        valorPedido += 25;
                        break;

                    case 3:
                        valorPedido += 8;
                        break;
                }
            }

            Pedido pedido = new Pedido(valorPedido);

            System.out.println("\nSubtotal: R$ " + valorPedido);

            pedido.calcularTotal();

            System.out.printf("Total do pedido: R$ %.2f%n", pedido.getTotal());

            int opcaoPagamento;

            do {

                System.out.println("\nForma de pagamento:");
                System.out.println("1 - PIX");
                System.out.println("2 - Cartão");
                System.out.println("3 - Dinheiro");
                System.out.print("Escolha: ");

                opcaoPagamento = sc.nextInt();

                if (opcaoPagamento < 1 || opcaoPagamento > 3) {
                    System.out.println("Erro: Digite apenas 1, 2 ou 3.");
                }

            } while (opcaoPagamento < 1 || opcaoPagamento > 3);

            if (opcaoPagamento == 1) {
                pedido.setFormaPagamento(FormaPagamento.PIX);
            } else if (opcaoPagamento == 2) {
                pedido.setFormaPagamento(FormaPagamento.CARTAO);
            } else {
                pedido.setFormaPagamento(FormaPagamento.DINHEIRO);
            }

            int pagamento;

            do {

                System.out.println("\nPagamento aprovado?");
                System.out.println("1 - Sim");
                System.out.println("2 - Não");
                System.out.print("Escolha: ");

                pagamento = sc.nextInt();

                if (pagamento != 1 && pagamento != 2) {
                    System.out.println("Erro: Digite apenas 1 ou 2.");
                }

            } while (pagamento != 1 && pagamento != 2);

            if (pagamento == 1) {
                pedido.setStatusPagamento(StatusPagamento.APROVADO);
            } else {
                pedido.setStatusPagamento(StatusPagamento.RECUSADO);
            }

            System.out.println();

            pedido.finalizarPedido();

        } catch (Exception e) {

            System.out.println("Erro: Entrada inválida.");

        } finally {

            sc.close();
        }
    }
}

class Cliente {

    private String email;
    private String senha;

    public Cliente(String email, String senha) {
        this.email = email;
        this.senha = senha;
    }

    public boolean validarLogin(String email, String senha) {
        return this.email.equals(email) &&
                this.senha.equals(senha);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}