package org.example.dominio;

public class FreteExpresso implements CalculadoraFrete {
    private final double multiplicador = 1.5;
    private final double taxaFixa = 10.0;

    public double calcularFrete(Entrega entrega){
        return entrega.getPeso() * multiplicador + taxaFixa;
    }


}
