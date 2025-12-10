package org.example;

import org.example.dominio.Entrega;
import org.example.excecoes.ValidarException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static junit.framework.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EntregaTest {
    @Test
    @DisplayName("Teste para verificar o funcionamento com entradas válidas")
    void deveCriarEntregaValida() {
        Entrega entrega = new Entrega("João", "Rua A", 10.0);

        assertEquals("João", entrega.getDestinatario());
        assertEquals("Rua São José", entrega.getEndereco());
        assertEquals(10.0, entrega.getPeso());
    }

    @Test
    @DisplayName("Teste para validar erro com Destinário nulo")
    void deveFalharQuandoDestinatarioForNulo() {
        assertThrows(ValidarException.class,
                () -> new Entrega(null, "Rua São José", 10.0));
    }
    @Test
    @DisplayName("Teste para verificar erro com endereço vazio")
    void deveFalharQuandoEnderecoForNulo() {
        assertThrows(ValidarException.class,
                () -> new Entrega("João", null, 10.0));
    }
    @Test
    @DisplayName("Teste para verificar o funcionamento com entrada inválida")
    void deveFalharQuandoPesoForZeroOuNegativo() {
        assertThrows(ValidarException.class,
                () -> new Entrega("João", "Rua A", 0.0));
    }
}
