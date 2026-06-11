package Sistema_de_Controle_de_Estacionamento_refector_1;

enum TipoVeiculo {
    CARRO,
    MOTO,
    CAMINHONETE
}

enum StatusVaga {
    DISPONIVEL,
    LOTADO,
    MANUTENCAO
}

enum StatusPagamento {
    APROVADO,
    RECUSADO,
    PENDENTE
}

abstract class SistemaVagas {

    public abstract void finalizarSaida();
}

final class Estacionamento extends SistemaVagas {

    private String placa;
    private TipoVeiculo tipoVeiculo;
    private int horasEstacionado;

    private StatusVaga statusVaga;
    private StatusPagamento statusPagamento;

    private double valorTotal;

    public Estacionamento(String placa, TipoVeiculo tipoVeiculo) {
        this.placa = placa;
        this.tipoVeiculo = tipoVeiculo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public TipoVeiculo getTipoVeiculo() {
        return tipoVeiculo;
    }

    public void setTipoVeiculo(TipoVeiculo tipoVeiculo) {
        this.tipoVeiculo = tipoVeiculo;
    }

    public int getHorasEstacionado() {
        return horasEstacionado;
    }

    public void setHorasEstacionado(int horasEstacionado) {
        this.horasEstacionado = horasEstacionado;
    }

    public StatusVaga getStatusVaga() {
        return statusVaga;
    }

    public void setStatusVaga(StatusVaga statusVaga) {
        this.statusVaga = statusVaga;
    }

    public StatusPagamento getStatusPagamento() {
        return statusPagamento;
    }

    public void setStatusPagamento(StatusPagamento statusPagamento) {
        this.statusPagamento = statusPagamento;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public void calcularValor() {

        if (horasEstacionado <= 1) {
            valorTotal = 10.0;
        } else {
            valorTotal = 10.0 + ((horasEstacionado - 1) * 5.0);
        }
    }

    @Override
    public void finalizarSaida() {

        if (statusPagamento == StatusPagamento.RECUSADO) {

            System.out.println("Pagamento não autorizado.");
            return;
        }

        if (statusPagamento == StatusPagamento.PENDENTE) {

            System.out.println("Pagamento pendente.");
            return;
        }

        System.out.println("Pagamento registrado.");
        System.out.println("Saída liberada.");
    }
}
