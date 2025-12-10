package org.example;

import org.example.dominio.*;
import org.example.factories.FreteRegistry;
import org.example.services.EntregaService;
import org.example.services.EtiquetaService;

public class App
{
    public static void main( String[] args )
    {
        FreteRegistry registry = new FreteRegistry();
        registry.registrar("EXP", new FreteExpresso());
        registry.registrar("PAD", new FretePadrao());
        registry.registrar("ECO", new FreteEconomico());

        Entrega entrega = new Entrega(
                "João Gomes",
                "Rua São José, 12",
                12.5
        );

        CalculadoraFrete frete = registry.criarTipoDeFrete("ECO");
        EtiquetaService etiquetaService = new EtiquetaService(frete);

        EntregaService textoFormatado = new EntregaService();
        String etiqueta = etiquetaService.gerarEtiqueta(entrega, textoFormatado);

        System.out.println(etiqueta);
    }
}

