package Execicio1_Sistema_de_Controle_de_biblioteca_escolar_refactor_2;

enum StatusMatricula {
    EXISTE,
    NAO_EXISTE,
    BLOQUEADA
}

enum StatusMulta {
    SEM_MULTA,
    COM_MULTA,
    EM_ANALISE
}

enum StatusLivro {
    DISPONIVEL,
    EMPRESTADO,
    RESERVADO
}

abstract class SistemaBiblioteca {

    public abstract void registrarEmprestimo();

}

final class Biblioteca extends SistemaBiblioteca {

    private StatusMatricula matricula;
    private StatusMulta multa;
    private StatusLivro livro;
    private int livrosEmprestados;
    private String codigoLivro;

    @Override
    public void registrarEmprestimo() {
        System.out.println("Registrando empréstimo...");
    }

    public StatusMatricula getMatricula() {
        return matricula;
    }

    public void setMatricula(StatusMatricula matricula) {
        this.matricula = matricula;
    }

    public StatusMulta getMulta() {
        return multa;
    }

    public void setMulta(StatusMulta multa) {
        this.multa = multa;
    }

    public StatusLivro getLivro() {
        return livro;
    }

    public void setLivro(StatusLivro livro) {
        this.livro = livro;
    }

    public int getLivrosEmprestados() {
        return livrosEmprestados;
    }

    public void setLivrosEmprestados(int livrosEmprestados) {
        this.livrosEmprestados = livrosEmprestados;
    }

    public String getCodigoLivro() {
        return codigoLivro;
    }

    public void setCodigoLivro(String codigoLivro) {
        this.codigoLivro = codigoLivro;
    }
}
