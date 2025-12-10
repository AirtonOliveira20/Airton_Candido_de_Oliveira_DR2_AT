package org.example;

import org.example.excecoes.ValidarException;

public class EtiquetaService {
    private final CalculadoraFrete calculadoraFrete;

    public EtiquetaService(CalculadoraFrete calculadoraFrete) {
        if (calculadoraFrete == null) {
            throw new ValidarException("A calculadora de frete não pode ser nula.");
        }
        this.calculadoraFrete = calculadoraFrete;
    }

}
