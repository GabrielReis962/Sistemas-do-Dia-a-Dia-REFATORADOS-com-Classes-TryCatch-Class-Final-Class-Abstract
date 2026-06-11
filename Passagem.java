package Exercício_7_Sistema_de_Contas_de_Usuário_refector_1;

public final class PlanoPremium extends ContaStreaming {

    private String qualidadeVideo;
    private int limiteTelas;
    private boolean permiteDownload;

    public PlanoPremium(String nomeUsuario, String email) {
        super(nomeUsuario, email, TipoPlano.PREMIUM);

        setPrecoBase(50.0);
        qualidadeVideo = "4K Ultra HD";
        limiteTelas = 4;
        permiteDownload = true;
    }

    @Override
    public String exibirBeneficios() {
        return "Qualidade: " + qualidadeVideo +
                "\nTelas Simultâneas: " + limiteTelas +
                "\nDownload Offline: Sim";
    }
}