package estados;

import models.Pedido;

public class EstadoEntregue extends EstadoPedidoBase {
    public EstadoEntregue(Pedido pedido) {
        super(pedido);
    }
}