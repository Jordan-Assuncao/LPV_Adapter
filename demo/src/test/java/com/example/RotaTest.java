package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RotaTest {

    @Test
    void deveRetornarDistanciaMilhas() {

        Rota rota = new Rota();

        rota.setDistancia("10 mi");

        assertEquals("10,00 mi", rota.getDistancia());
    }

    @Test
    void deveRetornarDistanciaQuilometros() {

        Rota rota = new Rota();

        rota.setDistancia("10 mi");

        assertEquals(16.09f, rota.getQuilometros());
    }

}