/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integrador.prog2.entities;

import integrador.prog2.config.Identificable;
import java.time.LocalDateTime;

/**
 *
 * @author facus
 */
public class Categoria extends Base{

    private String nombre;
    private String descripcion;

    public Categoria(Long id, boolean eliminado, LocalDateTime createdAt, String nombre, String descripcion) {
        super(id, eliminado, createdAt);
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

     @Override
    public void setId(Long id) {
       this.id = id;
    }

    @Override
    public String toString() {
        return "Id: " + id + "\n"
                + "nombre:" + nombre + "\n"
                + "descripcion: " + descripcion + "\n"
                + "Estado: " + eliminado;
    }

    

}
