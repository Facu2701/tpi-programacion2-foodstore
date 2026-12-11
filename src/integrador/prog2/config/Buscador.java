/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integrador.prog2.config;

import java.util.Collection;

/**
 *
 * @author facus
 */
public class Buscador<T extends Identificable<K>, K> {

    public T buscar(Collection<T> elementos, K idBuscado) {
        for (T elemento : elementos) {
// Gracias a la interfaz, puedo llamar a getId()
            if (elemento.getId().equals(idBuscado)) {
                return elemento; // ¡Encontrado!
            }
        }
        return null; // No estaba en la colección
    }
}
