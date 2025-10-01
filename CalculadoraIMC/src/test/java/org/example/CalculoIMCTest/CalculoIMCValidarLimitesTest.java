package org.example.CalculoIMCTest;

import org.example.CalculoIMC.CalculoIMC;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

public class CalculoIMCValidarLimitesTest {

    private static Method validarLimites;

    @BeforeAll
    static void init() throws Exception {
        validarLimites = CalculoIMC.class.getDeclaredMethod(
                "validarLimites",
                double.class, double.class, double.class
        );
        validarLimites.setAccessible(true);
    }

    private boolean callValidarLimites(double valor, double min, double max) {
        try {
            return (boolean) validarLimites.invoke(null, valor, min, max);
        } catch (Exception e) {
            throw new RuntimeException("Falha ao invocar validarLimites por reflexão", e);
        }
    }

    // ----------------------------
    // Testes de limites - PESO
    // Intervalo: [1.0, 650.0]
    // ----------------------------

    @Test
    void peso_minimo_inclusivo_deve_ser_valido() {
        assertTrue(callValidarLimites(1.0, 1.0, 650.0));
    }

    @Test
    void peso_imediatamente_abaixo_do_minimo_deve_ser_invalido() {
        double belowMin = Math.nextDown(1.0); // menor representável que 1.0
        assertFalse(callValidarLimites(belowMin, 1.0, 650.0));
    }

    @Test
    void peso_imediatamente_acima_do_minimo_deve_ser_valido() {
        double aboveMin = Math.nextUp(1.0); // maior representável que 1.0
        assertTrue(callValidarLimites(aboveMin, 1.0, 650.0));
    }

    @Test
    void peso_maximo_inclusivo_deve_ser_valido() {
        assertTrue(callValidarLimites(650.0, 1.0, 650.0));
    }

    @Test
    void peso_imediatamente_abaixo_do_maximo_deve_ser_valido() {
        double belowMax = Math.nextDown(650.0);
        assertTrue(callValidarLimites(belowMax, 1.0, 650.0));
    }

    @Test
    void peso_imediatamente_acima_do_maximo_deve_ser_invalido() {
        double aboveMax = Math.nextUp(650.0);
        assertFalse(callValidarLimites(aboveMax, 1.0, 650.0));
    }

    @Test
    void peso_valor_intermediario_deve_ser_valido() {
        assertTrue(callValidarLimites(80.0, 1.0, 650.0));
    }

    // ----------------------------
    // Testes de limites - ALTURA
    // Intervalo: [0.25, 2.50]
    // ----------------------------

    @Test
    void altura_minima_inclusiva_deve_ser_valida() {
        assertTrue(callValidarLimites(0.25, 0.25, 2.50));
    }

    @Test
    void altura_imediatamente_abaixo_do_minimo_deve_ser_invalida() {
        double belowMin = Math.nextDown(0.25);
        assertFalse(callValidarLimites(belowMin, 0.25, 2.50));
    }

    @Test
    void altura_imediatamente_acima_do_minimo_deve_ser_valida() {
        double aboveMin = Math.nextUp(0.25);
        assertTrue(callValidarLimites(aboveMin, 0.25, 2.50));
    }

    @Test
    void altura_maxima_inclusiva_deve_ser_valida() {
        assertTrue(callValidarLimites(2.50, 0.25, 2.50));
    }

    @Test
    void altura_imediatamente_abaixo_do_maximo_deve_ser_valida() {
        double belowMax = Math.nextDown(2.50);
        assertTrue(callValidarLimites(belowMax, 0.25, 2.50));
    }

    @Test
    void altura_imediatamente_acima_do_maximo_deve_ser_invalida() {
        double aboveMax = Math.nextUp(2.50);
        assertFalse(callValidarLimites(aboveMax, 0.25, 2.50));
    }

    @Test
    void altura_valor_intermediario_deve_ser_valida() {
        assertTrue(callValidarLimites(1.75, 0.25, 2.50));
    }
}