/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integrador.prog2.config;

import integrador.prog2.entities.Base;
import java.util.ArrayList;

/**
 *
 * @author facus
 */
public abstract class Repository  <T extends Base>{
    
    private ArrayList<T> lista;
    public void listar(){
        System.out.println(lista);
    }
    
    public void crear(T elemento){
        this.lista.add(elemento);
    }
    
    public void editar(T elemento){
        
    }
    
    public void Eliminar(T elemento){
        
    }
    
}
