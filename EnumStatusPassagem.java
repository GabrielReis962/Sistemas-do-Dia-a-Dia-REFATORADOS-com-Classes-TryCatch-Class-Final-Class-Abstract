package Exercício_7_Sistema_de_Contas_de_Usuário_refector_1;

public abstract class ContaStreaming {

    private String nomeUsuario;
    private String email;
    private TipoPlano tipoPlano;
    private double precoBase;

    public ContaStreaming(String nomeUsuario, String email, TipoPlano tipoPlano) {
        this.nomeUsuario = nomeUsuario;
        this.email = email;
        this.tipoPlano = tipoPlano;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public TipoPlano getTipoPlano() {
        return tipoPlano;
    }

    public void setTipoPlano(TipoPlano tipoPlano) {
        this.tipoPlano = tipoPlano;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;
    }

    public abstract String exibirBeneficios();

    @Override
    public String toString() {
        return "Nome: " + nomeUsuario +
                "\nEmail: " + email +
                "\nPlano: " + tipoPlano +
                "\nPreço: R$ " + precoBase +
                "\n" + exibirBeneficios();
    }
}
