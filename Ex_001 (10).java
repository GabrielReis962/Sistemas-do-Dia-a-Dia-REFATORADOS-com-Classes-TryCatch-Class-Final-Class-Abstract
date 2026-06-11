package Exercício_8_Sistema_de_Passagens_Aéreas_1;

public final class ClasseExecutiva extends Passagem {

    private boolean servicoBordoVip;
    private boolean acessoSalaVip;

    public ClasseExecutiva(String nome,
                           String voo,
                           double preco) {

        super(nome, voo, preco);

        servicoBordoVip = true;
        acessoSalaVip = true;
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoOriginal() * 1.5;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nClasse: Executiva" +
                "\nMalas Gratuitas: 2" +
                "\nServiço VIP: Sim" +
                "\nSala VIP: Sim" +
                "\nPreço Final: R$ " +
                String.format("%.2f", calcularPrecoFinal());
    }
}
