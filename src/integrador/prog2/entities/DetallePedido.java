/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integrador.prog2.entities;

import java.time.LocalDateTime;

/**
 *
 * @author facus
 */
public class DetallePedido extends Base {

    private int cantidad;
    private Double subtotal;
    private Producto producto;

    public DetallePedido(Long id, boolean eliminado, LocalDateTime createdAt, int cantidad, Double subtotal, Producto producto) {
        super(id, eliminado, createdAt);
        this.cantidad = cantidad;
        this.subtotal = subtotal;
        this.producto = producto;
    }

    public DetallePedido(int cantidad, Double subtotal, Producto producto) {
        super();
        setCantidad(cantidad);
        this.subtotal = CalcularSubtotal(producto);
        this.producto = producto;
    }

    public double CalcularSubtotal(Producto producto) {
        if (producto != null) {
            this.subtotal = producto.getPrecio() * cantidad;
        }
        return 0.0;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {

        if (cantidad >= 0) {
            this.cantidad = cantidad;
        }

    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    @Override
    public String toString() {
        return "DetallePedido{" + "cantidad=" + cantidad + ", subtotal=" + subtotal + ", producto=" + producto + '}';
    }
    
    @Override
    public void setId(Long id) {
        this.id = id;
    }
}
