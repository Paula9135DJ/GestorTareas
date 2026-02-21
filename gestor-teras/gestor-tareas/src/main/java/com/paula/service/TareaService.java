package com.paula.service;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.paula.model.Tarea;
import com.paula.exceptions.TareaCompletadaException;
import com.paula.exceptions.TareaNoencontradaException;

public class TareaService {
    private static final Logger log = LoggerFactory.getLogger(TareaService.class);
    //private Tarea tareaActual;
    private ValidacionService validacionService = new ValidacionService();
    private List<Tarea> tareas;

    public TareaService(){
        tareas = new ArrayList<>();
    }

    public void agregarTarea(int id, String descripcion){
        validacionService.validarDescripcion(descripcion);
        tareas.add(new Tarea(id, descripcion)); 
        log.info("Tarea registrada exitosamente ");     
    }

    public List<Tarea> listarTarea(){
        log.info("Listando tareas");
        return tareas;
        
    }

    public void completarTarea(int id){   
        log.info("Tarea completada");     
        for (Tarea tarea : tareas) {   
            tarea = getTareaById(id);                    
            if (tarea != null) {
                if (!tarea.isCompletada()) {
                    tarea.setCompletada(true);                     
                }else{
                    throw new TareaCompletadaException("La tarea ya fue completada");
                }                
            }
            break; 
        }
      
    }

    public void eliminarTarea(int id){
        tareas.removeIf(t -> t.getId()== id);
        log.info("Tarea eliminada ");       
    }

    public Tarea getTareaById(int id) {
        for (Tarea tarea : tareas) {   
            if (tarea != null && tarea.getId() == id) {
                return tarea;
            } else {
            throw new TareaNoencontradaException("La tarea no existe");
            }  

        }
        return null;        
        
    }

}
