package org.example.dominio;

import org.example.excecoes.ValidarException;

public class Entrega {
    private final String destinatario;
    private final String endereco;
    private final double pesoDoPedido;
    private final int pesoMinimo = 0;

    public Entrega(String destinatario, String endereco, double pesoDoPedido) {

        if (destinatario == null) {
            throw new ValidarException("Entrada inválida. Destinário não pode ser vazio.");
        }

        if (endereco == null) {
            throw new ValidarException("Entrada inválida. O endereço não pode ser vazio.");
        }

        if (pesoDoPedido <= pesoMinimo) {
            throw new ValidarException("Entrada inválida. O peso deve ser maior que zero.");
        }

        this.destinatario = destinatario;
        this.endereco = endereco;
        this.pesoDoPedido = pesoDoPedido;
    }
    public String getDestinatario() {
        return destinatario;
    }

    public String getEndereco() {
        return endereco;
    }

    public double getPeso() {
        return pesoDoPedido;
    }

}
