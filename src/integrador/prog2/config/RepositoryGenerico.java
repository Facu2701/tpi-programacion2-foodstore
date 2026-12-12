/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integrador.prog2.config;

import integrador.prog2.entities.Base;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 *
 * @author facus
 */
public abstract class RepositoryGenerico<T extends Base> {

    private ArrayList<T> lista = new ArrayList<>();

    public T guardar(T elemento) {
        if (elemento == null) {
            return null;
        }
        lista.add(elemento);
        return elemento;
    }

    public T buscar(Long id) {
        for (T elemento : lista) {
            if (elemento.getId().equals(id)) {
                return elemento;
            }
        }
        return null;
    }

    public List<T> listarActivos(List<T> elementos) {
        List<T> resultado = new ArrayList<>();
        for (T elemento : lista) {
            if (!elemento.isEliminado()) {
                resultado.add(elemento);
            }
        }
        return resultado;
    }

    public boolean eliminarLogico(Long id) {
        T encontrado = buscar(id);
        if (encontrado == null) {
            return false;
        }
        encontrado.setEliminado(true);
        return true;

    }

}
