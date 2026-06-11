package SistemaDelivery;

    enum FormaPagamento {
        PIX,
        CARTAO,
        DINHEIRO
    }

    enum StatusPagamento {
        APROVADO,
        RECUSADO
    }

    enum StatusPedido {
        RECEBIDO,
        EM_PREPARO,
        ENTREGUE
    }

    abstract class SistemaPedido {

        public abstract void finalizarPedido();
    }

    final class Pedido extends SistemaPedido {

        private double valorPedido;
        private double total;

        private FormaPagamento formaPagamento;
        private StatusPagamento statusPagamento;
        private StatusPedido statusPedido;

        public Pedido(double valorPedido) {
            this.valorPedido = valorPedido;
        }

        public double getValorPedido() {
            return valorPedido;
        }

        public void setValorPedido(double valorPedido) {
            this.valorPedido = valorPedido;
        }

        public double getTotal() {
            return total;
        }

        public void setTotal(double total) {
            this.total = total;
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

        public StatusPedido getStatusPedido() {
            return statusPedido;
        }

        public void setStatusPedido(StatusPedido statusPedido) {
            this.statusPedido = statusPedido;
        }

        public void calcularTotal() {

            if (valorPedido < 50) {

                total = valorPedido + 8;
                System.out.println("Taxa de entrega: R$ 8,00");

            } else {

                total = valorPedido;
                System.out.println("Frete grátis!");
            }
        }

        @Override
        public void finalizarPedido() {

            if (statusPagamento == StatusPagamento.RECUSADO) {

                System.out.println("Pagamento não autorizado.");
                return;
            }

            int numeroPedido = (int) (Math.random() * 10000);

            System.out.println("Número do pedido: " + numeroPedido);
            System.out.println("Pedido registrado.");

            statusPedido = StatusPedido.RECEBIDO;
            System.out.println("Status: " + statusPedido);

            System.out.println("Pedido enviado para cozinha.");

            statusPedido = StatusPedido.EM_PREPARO;
            System.out.println("Status: " + statusPedido);

            statusPedido = StatusPedido.ENTREGUE;
            System.out.println("Status: " + statusPedido);

            System.out.println("Pedido realizado com sucesso!");
        }
    }