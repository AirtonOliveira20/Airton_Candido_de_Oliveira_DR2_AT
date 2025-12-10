package org.example.factories;


import org.example.dominio.CalculadoraFrete;

public interface FreteFactory {
    CalculadoraFrete criarTipoDeFrete(String tipo);
}