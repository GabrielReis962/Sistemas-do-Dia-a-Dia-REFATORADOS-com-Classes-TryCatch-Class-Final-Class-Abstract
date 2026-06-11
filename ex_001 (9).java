package Exercício_8_Sistema_de_Passagens_Aéreas_1;

public abstract class Passagem {

    private String nomePassageiro;
    private String numeroVoo;
    private double precoOriginal;
    private EnumStatusPassagem status;

    public Passagem(String nomePassageiro,
                    String numeroVoo,
                    double precoOriginal) {

        this.nomePassageiro = nomePassageiro;
        this.numeroVoo = numeroVoo;
        this.precoOriginal = precoOriginal;
        this.status = EnumStatusPassagem.CONFIRMADA;
    }

    public String getNomePassageiro() {
        return nomePassageiro;
    }

    public String getNumeroVoo() {
        return numeroVoo;
    }

    public double getPrecoOriginal() {
        return precoOriginal;
    }

    public EnumStatusPassagem getStatus() {
        return status;
    }

    public abstract double calcularPrecoFinal();

    @Override
    public String toString() {
        return "Passageiro: " + nomePassageiro +
                "\nVoo: " + numeroVoo +
                "\nPreço Original: R$ " +
                String.format("%.2f", precoOriginal) +
                "\nStatus: " + status;
    }
}
