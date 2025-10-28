package estados;

import models.Pedido;

public class EstadoNovo extends EstadoPedidoBase {
    public EstadoNovo(Pedido pedido) {
        super(pedido);
    }

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pagamento recebido. Alterando estado para PAGO.");
        pedido.setEstado(pedido.getEstadoPago());
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("models.Pedido cancelado. Alterando estado para CANCELADO.");
        pedido.setEstado(pedido.getEstadoCancelado());
    }
}