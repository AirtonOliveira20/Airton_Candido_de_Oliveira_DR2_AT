package org.example;

public class EntregaTextoFormatado {
    public String formatar(Entrega entrega) {
        return "Entrega:\n" +
                "Destinatário: " + entrega.getDestinatario() + "\n" +
                "Endereço: " + entrega.getEndereco() + "\n" +
                "Peso: " + entrega.getPeso() + " kg";

    }
}
