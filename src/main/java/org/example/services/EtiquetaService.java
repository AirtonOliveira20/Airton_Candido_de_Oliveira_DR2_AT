package org.example.services;

import org.example.dominio.CalculadoraFrete;
import org.example.dominio.Entrega;
import org.example.excecoes.ValidarException;

public class EtiquetaService {
    private final CalculadoraFrete calculadoraFrete;

    public EtiquetaService(CalculadoraFrete calculadoraFrete) {
        if (calculadoraFrete == null) {
            throw new ValidarException("A calculadora de frete não pode ser nula.");
        }
        this.calculadoraFrete = calculadoraFrete;
    }

    public String gerarEtiqueta(Entrega entrega, EntregaService formatador) {

        double valor = calculadoraFrete.calcularFrete(entrega);
        String textoBase = formatador.formatarTextoComDadosDeEntrega(entrega);

        return textoBase +
                "\nValor do Frete: R$ " + String.format("%.2f", valor);
    }

}
