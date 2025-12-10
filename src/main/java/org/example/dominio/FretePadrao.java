package org.example.dominio;

public class FretePadrao  implements CalculadoraFrete {
    private final double multiplicador = 1.2;


    public double calcularFrete(Entrega entrega){
        return entrega.getPeso() * multiplicador;
    }
}
