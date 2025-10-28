package estados;

import models.Pedido;

public class EstadoEnviado extends EstadoPedidoBase {
    public EstadoEnviado(Pedido pedido) {
        super(pedido);
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("models.Pedido entregue ao cliente. Alterando estado para ENTREGUE.");
        pedido.setEstado(pedido.getEstadoEntregue());
    }

}