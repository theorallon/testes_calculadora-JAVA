package com;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {

    @Test
    void deveSomar() {
        double resultado = Operacoes.soma(2, 3);
        assertEquals(5.0, resultado);
    }

    @Test
    void deveSubitrair() {
        double resultado = Operacoes.subtracao(10, 7);
        assertEquals(3.0, resultado);
    }

    @Test
    void deveMultiplicar() {
        double resultado = Operacoes.multiplicacao(10, 7);
        assertEquals(70.0, resultado);
    }

    @Test
    void deveDividir() {
        double resultado = Operacoes.divisao(10, 2);
        assertEquals(5.0, resultado);
    }

}