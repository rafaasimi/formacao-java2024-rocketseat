package dev.rafaelsimionato.gestao_vagas;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PrimeiroTeste {

    @Test
    public void deveSerPossivelCalcularDoisNumeros() {
        var resultado = calculate(2, 3);
        assertEquals(5, resultado);
    }

    @Test
    public void deveRetornarValorIncorreto() {
        var resultado = calculate(2, 3);
        assertNotEquals(6, resultado);
    }

    public static int calculate(int num1, int num2) {
        return num1 + num2;
    }

}
