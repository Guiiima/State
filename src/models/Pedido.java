package models;

import estados.*;

public class Pedido {

    private final EstadoPedido estadoNovo;
    private final EstadoPedido estadoPago;
    private final EstadoPedido estadoEnviado;
    private final EstadoPedido estadoEntregue;
    private final EstadoPedido estadoCancelado;

    private EstadoPedido estadoAtual;

    public Pedido() {
        this.estadoNovo = new EstadoNovo(this);
        this.estadoPago = new EstadoPago(this);
        this.estadoEnviado = new EstadoEnviado(this);
        this.estadoEntregue = new EstadoEntregue(this);
        this.estadoCancelado = new EstadoCancelado(this);

        this.estadoAtual = estadoNovo;
        System.out.println("Novo pedido criado. Estado: Novo");
    }

    public void pagar() {
        estadoAtual.pagar(this);
    }

    public void enviar() {
        estadoAtual.enviar(this);
    }

    public void entregar() {
        estadoAtual.entregar(this);
    }

    public void cancelar() {
        estadoAtual.cancelar(this);
    }


    public void setEstado(EstadoPedido novoEstado) {
        this.estadoAtual = novoEstado;
    }

    public String getNomeEstadoAtual() {
        return this.estadoAtual.getClass().getSimpleName().replace("Estado", "");
    }

    public EstadoPedido getEstadoNovo() { return estadoNovo; }
    public EstadoPedido getEstadoPago() { return estadoPago; }
    public EstadoPedido getEstadoEnviado() { return estadoEnviado; }
    public EstadoPedido getEstadoEntregue() { return estadoEntregue; }
    public EstadoPedido getEstadoCancelado() { return estadoCancelado; }
}