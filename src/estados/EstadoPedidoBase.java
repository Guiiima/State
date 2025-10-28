package estados;

import models.Pedido;

public abstract class EstadoPedidoBase implements EstadoPedido {

    protected Pedido pedido;

    public EstadoPedidoBase(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void pagar(Pedido pedido) {
        throw new IllegalStateException("Não é possível pagar o pedido neste estado: " + this.getClass().getSimpleName());
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new IllegalStateException("Não é possível enviar o pedido neste estado: " + this.getClass().getSimpleName());
    }

    @Override
    public void entregar(Pedido pedido) {
        throw new IllegalStateException("Não é possível entregar o pedido neste estado: " + this.getClass().getSimpleName());
    }

    @Override
    public void cancelar(Pedido pedido) {
        throw new IllegalStateException("Não é possível cancelar o pedido neste estado: " + this.getClass().getSimpleName());
    }
}