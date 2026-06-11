package Exercício_7_Sistema_de_Contas_de_Usuário_refector_1;

public class PlanoPadrao extends ContaStreaming {

    private String qualidadeVideo;
    private int limiteTelas;

    public PlanoPadrao(String nomeUsuario, String email) {
        super(nomeUsuario, email, TipoPlano.PADRAO);

        setPrecoBase(30.0);
        qualidadeVideo = "Full HD";
        limiteTelas = 2;
    }

    @Override
    public String exibirBeneficios() {
        return "Qualidade: " + qualidadeVideo +
                "\nTelas Simultâneas: " + limiteTelas;
    }
}