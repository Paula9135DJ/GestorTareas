package com.paula.model;

public class Tarea {
    private int id;
    private String descripcion;
    private boolean completada;

    public Tarea(int id, String descripcion){
        this.id = id;
        this.descripcion = descripcion;
        this.completada = false;
    }

   public String getDescripcion() {
       return descripcion;
   }

   public int getId() {
       return id;
   }

   public boolean isCompletada(){
    return completada;
   }

   public void setCompletada(boolean completada){
    this.completada= completada;
   }

   @Override
   public String toString(){
    String estado = this.completada ? "[Completada]" : "[Pendiente]";
    return id + ". " + descripcion + " " + estado;
   }


}
