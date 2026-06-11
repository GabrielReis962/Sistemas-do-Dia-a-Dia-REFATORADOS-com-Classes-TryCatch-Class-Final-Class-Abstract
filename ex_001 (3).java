package Sistema_de_Reserva_de_Hotel_1;

    enum FormaPagamento {
    PIX,
    CARTAO
}

    enum StatusPagamento {
        SIM,
        NAO
    }

    abstract class SistemaReserva {

        public abstract void confirmarReserva();
    }

    final class Reserva extends SistemaReserva {

        private String cidade;
        private String checkIn;
        private String checkOut;
        private int hospedes;
        private FormaPagamento formaPagamento;
        private StatusPagamento statusPagamento;
        private double total;

        public Reserva(String cidade, String checkIn, String checkOut,
                       int hospedes, FormaPagamento formaPagamento,
                       StatusPagamento statusPagamento, double total) {

            this.cidade = cidade;
            this.checkIn = checkIn;
            this.checkOut = checkOut;
            this.hospedes = hospedes;
            this.formaPagamento = formaPagamento;
            this.statusPagamento = statusPagamento;
            this.total = total;
        }

        public String getCidade() {
            return cidade;
        }

        public void setCidade(String cidade) {
            this.cidade = cidade;
        }

        public String getCheckIn() {
            return checkIn;
        }

        public void setCheckIn(String checkIn) {
            this.checkIn = checkIn;
        }

        public String getCheckOut() {
            return checkOut;
        }

        public void setCheckOut(String checkOut) {
            this.checkOut = checkOut;
        }

        public int getHospedes() {
            return hospedes;
        }

        public void setHospedes(int hospedes) {
            this.hospedes = hospedes;
        }

        public FormaPagamento getFormaPagamento() {
            return formaPagamento;
        }

        public void setFormaPagamento(FormaPagamento formaPagamento) {
            this.formaPagamento = formaPagamento;
        }

        public StatusPagamento getStatusPagamento() {
            return statusPagamento;
        }

        public void setStatusPagamento(StatusPagamento statusPagamento) {
            this.statusPagamento = statusPagamento;
        }

        public double getTotal() {
            return total;
        }

        public void setTotal(double total) {
            this.total = total;
        }

        @Override
        public void confirmarReserva() {

            if (statusPagamento == StatusPagamento.NAO) {
                System.out.println("Pagamento recusado.");
                return;
            }

            System.out.println("Cidade: " + cidade);
            System.out.println("Check-in: " + checkIn);
            System.out.println("Check-out: " + checkOut);
            System.out.println("Hóspedes: " + hospedes);
            System.out.println("Forma de pagamento: " + formaPagamento);
            System.out.println("Valor total: R$ " + total);

            System.out.println("Hospedagem registrada.");
            System.out.println("Confirmação enviada por e-mail.");
            System.out.println("Reserva confirmada.");
        }
    }

    class Quarto {

        private int numero;
        private double valorDiaria;

        public Quarto(int numero, double valorDiaria) {
            this.numero = numero;
            this.valorDiaria = valorDiaria;
        }

        public int getNumero() {
            return numero;
        }

        public void setNumero(int numero) {
            this.numero = numero;
        }

        public double getValorDiaria() {
            return valorDiaria;
        }

        public void setValorDiaria(double valorDiaria) {
            this.valorDiaria = valorDiaria;
        }
    }