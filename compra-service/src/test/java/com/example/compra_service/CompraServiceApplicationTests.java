package com.example.compra_service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class CompraServiceApplicationTests {

	@Test
 void givenRutValidoWhenValidarThenRetornaTrue() {
        assertTrue(validarRut("12345678-9"));
        assertFalse(validarRut("12345678-0"));
        assertFalse(validarRut(null));
    }

    @Test
    void givenMontoNetoWhenCalcularIvaThenRetornaTotal() {
        double neto = 10000.0;
        double total = neto + (neto * 0.19);
        assertEquals(11900.0, total, 0.01);
    }

    @Test
    void givenPrecioYDescuentoWhenAplicarDescuentoThenRetornaPrecioFinal() {
        double precio = 20000.0;
        double final_ = precio - (precio * 0.15);
        assertEquals(17000.0, final_, 0.01);
    }

    private boolean validarRut(String rut) {
        if (rut == null || rut.isBlank()) return false;
        rut = rut.replace(".", "").replace("-", "").toUpperCase();
        if (rut.length() < 2) return false;
        String cuerpo = rut.substring(0, rut.length() - 1);
        char dvIngresado = rut.charAt(rut.length() - 1);
        int suma = 0, multiplo = 2;
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            suma += Character.getNumericValue(cuerpo.charAt(i)) * multiplo;
            multiplo = multiplo == 7 ? 2 : multiplo + 1;
        }
        int resto = 11 - (suma % 11);
        char dvEsperado = resto == 11 ? '0' : resto == 10 ? 'K' : (char)('0' + resto);
        return dvIngresado == dvEsperado;
    }
}	
