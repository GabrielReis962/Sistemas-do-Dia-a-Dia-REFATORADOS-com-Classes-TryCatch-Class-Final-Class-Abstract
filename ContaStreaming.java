package Execicio1_Sistema_de_Controle_de_biblioteca_escolar_refactor_2;

import java.util.Scanner;

public class BibliotecaEscolar {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Biblioteca biblioteca = new Biblioteca();

            System.out.println("=== SISTEMA DE CONTROLE DE BIBLIOTECA ===");

            System.out.println("\nStatus da matrícula:");
            System.out.println("1 - EXISTE");
            System.out.println("2 - NAO_EXISTE");
            System.out.println("3 - BLOQUEADA");
            System.out.print("Escolha: ");
            int opMatricula = sc.nextInt();

            switch (opMatricula) {
                case 1:
                    biblioteca.setMatricula(StatusMatricula.EXISTE);
                    break;
                case 2:
                    biblioteca.setMatricula(StatusMatricula.NAO_EXISTE);
                    break;
                default:
                    biblioteca.setMatricula(StatusMatricula.BLOQUEADA);
            }

            if (biblioteca.getMatricula() == StatusMatricula.NAO_EXISTE) {
                System.out.println("Aluno não encontrado.");
                return;
            }

            if (biblioteca.getMatricula() == StatusMatricula.BLOQUEADA) {
                System.out.println("Matrícula bloqueada.");
                return;
            }

            System.out.println("\nSituação da multa:");
            System.out.println("1 - SEM_MULTA");
            System.out.println("2 - COM_MULTA");
            System.out.println("3 - EM_ANALISE");
            System.out.print("Escolha: ");
            int opMulta = sc.nextInt();

            switch (opMulta) {
                case 1:
                    biblioteca.setMulta(StatusMulta.SEM_MULTA);
                    break;
                case 2:
                    biblioteca.setMulta(StatusMulta.COM_MULTA);
                    break;
                default:
                    biblioteca.setMulta(StatusMulta.EM_ANALISE);
            }

            if (biblioteca.getMulta() == StatusMulta.COM_MULTA) {
                System.out.println("Empréstimo bloqueado por multa.");
                return;
            }

            if (biblioteca.getMulta() == StatusMulta.EM_ANALISE) {
                System.out.println("Multa em análise.");
                return;
            }

            System.out.print("\nQuantidade de livros emprestados: ");
            biblioteca.setLivrosEmprestados(sc.nextInt());

            if (biblioteca.getLivrosEmprestados() >= 3) {
                System.out.println("Limite de empréstimos atingido.");
                return;
            }

            sc.nextLine();

            System.out.print("Código do livro: ");
            biblioteca.setCodigoLivro(sc.nextLine());

            System.out.println("\nStatus do livro:");
            System.out.println("1 - DISPONIVEL");
            System.out.println("2 - EMPRESTADO");
            System.out.println("3 - RESERVADO");
            System.out.print("Escolha: ");
            int opLivro = sc.nextInt();

            switch (opLivro) {
                case 1:
                    biblioteca.setLivro(StatusLivro.DISPONIVEL);
                    break;
                case 2:
                    biblioteca.setLivro(StatusLivro.EMPRESTADO);
                    break;
                default:
                    biblioteca.setLivro(StatusLivro.RESERVADO);
            }

            if (biblioteca.getLivro() != StatusLivro.DISPONIVEL) {
                System.out.println("Livro indisponível.");
                return;
            }

            System.out.println("\nCódigo do livro: " + biblioteca.getCodigoLivro());

            biblioteca.registrarEmprestimo();

            System.out.println("Atualizando estoque...");
            System.out.println("Empréstimo realizado com sucesso.");

        } catch (Exception e) {
            System.out.println("Erro: Digite apenas valores válidos.");
        } finally {
            sc.close();
        }
    }
}

