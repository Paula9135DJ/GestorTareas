package com.paula;

import java.util.Scanner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.paula.service.TareaService;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

   public static void main(String[] args) {
        TareaService service = new TareaService();
        log.info("Iniciando gestor de tareas");

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("""                    
                    ---GESTOR DE TAREAS---
                    1. Agregar Tarea
                    2. Listar tareas
                    3. Completar tarea
                    4. Eliminar tarea
                    5. Salir                    
                    Ingrese una opción:
                       """);
                    
                    opcion = sc.nextInt();
                    sc.nextLine();
            
            switch (opcion) {
                case 1:
                    try {
                        System.out.print("Ingrese ID tarea ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Ingrese Descripción de tarea: ");
                        String descripcion = sc.nextLine();
                        service.agregarTarea(id, descripcion);
                        
                    } catch (Exception e) {

                        log.error(e.getMessage());
                    }           
                    break;

                case 2:
                    service.listarTarea().forEach(System.out::println);
                    break;
                
                case 3:

                    try {
                        System.out.print("Ingrese el ID de la tarea que desea completar ");
                        service.completarTarea(sc.nextInt());
                    } catch (Exception e) {

                        log.error(e.getMessage());
                    }
                    break;
                
                case 4:
                    try {
                        System.out.print("Ingrese el ID de la tarea que desea eliminar ");
                        service.eliminarTarea(sc.nextInt());                       
                    } catch (Exception e) {
                        log.error(e.getMessage());
                    }
                    
                    break;

                default:
                    break;
            }

        } while (opcion != 5);        
        log.info("Saliendo del programa....");
        sc.close();
    }

}