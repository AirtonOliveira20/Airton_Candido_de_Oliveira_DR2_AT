package org.example.dominio;

public class FreteEconomico  implements CalculadoraFrete {
    private final double multiplicador = 1.1;
    private final double taxaFixaDeDesconto = 5;

    public double calcularFrete(Entrega entrega){
        return entrega.getPeso() * multiplicador - taxaFixaDeDesconto;
    }
}
