package com.paula.service;

//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;

import com.paula.exceptions.DatosInvalidosException;

public class ValidacionService {

    //private static final Logger log = LoggerFactory.getLogger(ValidacionService.class);

    public void validarDescripcion(String descripcion){
            if (descripcion == null || descripcion.isEmpty()) {                
                throw new DatosInvalidosException("La descripcion no puede ser nula ni vacia ");
                }
        }

}
