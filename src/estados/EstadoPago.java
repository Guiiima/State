package estados;

import models.Pedido;

public class EstadoPago extends EstadoPedidoBase {
    public EstadoPago(Pedido pedido) {
        super(pedido);
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("models.Pedido enviado ao cliente. Alterando estado para ENVIADO.");
        pedido.setEstado(pedido.getEstadoEnviado());
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("models.Pedido (pago) cancelado. Processando reembolso. Alterando estado para CANCELADO.");
        pedido.setEstado(pedido.getEstadoCancelado());
    }
}