# 🧩 Padrão de Projeto - State (Gestão de Pedidos)

Implementação em **Java** do padrão comportamental **State**, que demonstra como gerenciar o ciclo de vida de um objeto `Pedido` cujos comportamentos mudam conforme seu estado interno — como *Novo*, *Pago*, *Enviado*, *Entregue* e *Cancelado* — evitando o uso excessivo de condicionais (`if/else`, `switch`).

---

## 🎯 O Problema

Em um sistema de e-commerce, um `Pedido` passa por diversos estados:

- **Novo**
- **Pago**
- **Enviado**
- **Entregue**
- **Cancelado**

Cada ação (`pagar()`, `enviar()`, `cancelar()`) depende do estado atual.  
Uma abordagem ingênua concentra toda a lógica na classe `Pedido`:

```java
// Abordagem RUIM (sem o padrão State)
public class Pedido {
    private String estado; // "NOVO", "PAGO", "ENVIADO"...

    public void pagar() {
        if (estado.equals("NOVO")) {
            this.estado = "PAGO";
            System.out.println("Pedido pago.");
        } else {
            throw new IllegalStateException("Pedido não pode ser pago neste estado.");
        }
    }

    public void enviar() {
        if (estado.equals("PAGO")) {
            this.estado = "ENVIADO";
            System.out.println("Pedido enviado.");
        } else {
            throw new IllegalStateException("Pedido não pode ser enviado neste estado.");
        }
    }
}
```

Essa implementação **viola o Princípio Aberto/Fechado (Open/Closed Principle)**.  
Adicionar novos estados exige alterar todos os métodos, tornando o código frágil e difícil de manter.

---

## ✨ A Solução (State Pattern)

O padrão **State** encapsula o comportamento de cada estado em sua própria classe, tornando o código modular e extensível.

**Componentes principais:**

1. **Contexto (`Pedido`)** — contém uma referência ao estado atual e delega as ações.
2. **Interface (`EstadoPedido`)** — define as operações possíveis (`pagar()`, `enviar()`, `cancelar()`...).
3. **Estados concretos (`EstadoNovo`, `EstadoPago`, etc.)** — implementam o comportamento específico de cada estado.

Cada classe de estado:
- Executa ações válidas e altera o estado do `Pedido`.
- Trata ações inválidas lançando exceções ou ignorando-as.

Com isso, novos estados podem ser adicionados sem modificar o código existente.

---

## 📂 Estrutura do Projeto

```
.
├── EstadoCancelado.java
├── EstadoEntregue.java
├── EstadoEnviado.java
├── EstadoNovo.java
├── EstadoPago.java
├── EstadoPedido.java         # Interface do Estado
├── EstadoPedidoBase.java     # Classe Abstrata opcional
├── Pedido.java               # O Contexto
└── Main.java                 # Demonstração
```

---

## 🚀 Como Executar

O projeto é feito em **Java puro** e não requer dependências externas.

1. Compile os arquivos:
   ```bash
   javac *.java
   ```

2. Execute o programa:
   ```bash
   java Main
   ```

---

## 📋 Exemplo de Saída

```text
--- Fluxo 1: Pedido bem-sucedido ---
Novo pedido criado. Estado: Novo
Estado atual: Novo
Pagamento recebido. Alterando estado para PAGO.
Estado atual: Pago
Pedido enviado ao cliente. Alterando estado para ENVIADO.
Estado atual: Enviado
Pedido entregue ao cliente. Alterando estado para ENTREGUE.
Estado atual: Entregue

--- Fluxo 2: Pedido cancelado após pagamento ---
Novo pedido criado. Estado: Novo
Estado atual: Novo
Pagamento recebido. Alterando estado para PAGO.
Estado atual: Pago
Pedido (pago) cancelado. Processando reembolso. Alterando estado para CANCELADO.
Estado atual: Cancelado

--- Fluxo 3: Tentativa de ação inválida ---
Novo pedido criado. Estado: Novo
Estado atual: Novo
Tentando ENVIAR um pedido NOVO...
ERRO CAPTURADO: Não é possível enviar o pedido neste estado: EstadoNovo
Estado final: Novo
```

---

## 🧠 Conceitos Envolvidos

- Padrão de Projeto **State**
- **Encapsulamento de comportamento**
- **Delegação**
- **Princípio Aberto/Fechado (OCP)**
- **Responsabilidade Única (SRP)**

---

## 🧑‍💻 Autor

Projeto desenvolvido por *Guilherme Henrique* como exemplo didático do uso do **padrão State** em aplicações Java.
