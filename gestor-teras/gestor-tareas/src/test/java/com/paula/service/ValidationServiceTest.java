package com.paula.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.paula.exceptions.DatosInvalidosException;

public class ValidationServiceTest {
    ValidacionService VS;

    @BeforeEach
    void setUp(){
        VS = new ValidacionService();
    }

    @Test
    void testValidarDescripcion_incorrecto_null(){
        String descripcion = null;
        assertThrows(DatosInvalidosException.class, () -> VS.validarDescripcion(descripcion));
    }

    @Test
    void testvalidarDescripcion_incorrecto_vacio() {
        assertThrows(DatosInvalidosException.class, () -> VS.validarDescripcion(""));
    }

    @Test
    void testvalidarDescripcion_correcto_descrip() {
        String descripcion= "Tarea1";
        assertDoesNotThrow(() -> VS.validarDescripcion(descripcion));
    }
}
