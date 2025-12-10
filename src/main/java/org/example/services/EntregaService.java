package org.example.services;

import org.example.dominio.Entrega;

public class EntregaService {
    public String formatarTextoComDadosDeEntrega(Entrega entrega) {
        return "Entrega:\n" +
                "Destinatário: " + entrega.getDestinatario() + "\n" +
                "Endereço: " + entrega.getEndereco() + "\n" +
                "Peso: " + entrega.getPeso() + " kg";

    }
}
