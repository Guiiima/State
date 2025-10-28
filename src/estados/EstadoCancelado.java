package estados;

import models.Pedido;

public class EstadoCancelado extends EstadoPedidoBase {
    public EstadoCancelado(Pedido pedido) {
        super(pedido);
    }

}