package org.example.factories;

import org.example.dominio.CalculadoraFrete;
import org.example.excecoes.ValidarException;

import java.util.HashMap;
import java.util.Map;

public class FreteRegistry implements FreteFactory {
    private final Map<String, CalculadoraFrete> estrategias = new HashMap<>();

    public void registrar (String tipo, CalculadoraFrete calcularFrete) {
        estrategias.put(tipo, calcularFrete);
    }

    @Override
    public CalculadoraFrete criarTipoDeFrete(String tipo) {
        if (!estrategias.containsKey(tipo)) {
            throw new ValidarException("Tipo de frete inválido: " + tipo);
        }
        return estrategias.get(tipo);
    }
}

