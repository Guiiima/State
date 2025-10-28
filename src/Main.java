import models.Pedido;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- Fluxo 1: models.Pedido bem-sucedido ---");
        Pedido pedido1 = new Pedido();
        System.out.println("Estado atual: " + pedido1.getNomeEstadoAtual());

        pedido1.pagar();
        System.out.println("Estado atual: " + pedido1.getNomeEstadoAtual());

        pedido1.enviar();
        System.out.println("Estado atual: " + pedido1.getNomeEstadoAtual());

        pedido1.entregar();
        System.out.println("Estado atual: " + pedido1.getNomeEstadoAtual());

        System.out.println("\n--- Fluxo 2: models.Pedido cancelado após pagamento ---");
        Pedido pedido2 = new Pedido();
        System.out.println("Estado atual: " + pedido2.getNomeEstadoAtual());

        pedido2.pagar();
        System.out.println("Estado atual: " + pedido2.getNomeEstadoAtual());

        pedido2.cancelar();
        System.out.println("Estado atual: " + pedido2.getNomeEstadoAtual());

        System.out.println("\n--- Fluxo 3: Tentativa de ação inválida ---");
        Pedido pedido3 = new Pedido();
        System.out.println("Estado atual: " + pedido3.getNomeEstadoAtual());

        try {
            System.out.println("Tentando ENVIAR um pedido NOVO...");
            pedido3.enviar();
        } catch (IllegalStateException e) {
            System.out.println("ERRO CAPTURADO: " + e.getMessage());
        }

        System.out.println("Estado final: " + pedido3.getNomeEstadoAtual());
    }
}