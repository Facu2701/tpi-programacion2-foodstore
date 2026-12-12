/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integrador.prog2.entities;

import integrador.prog2.enums.Estado;
import integrador.prog2.enums.FormaPago;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 *
 * @author facus
 */
public class Pedido extends Base implements Calculable {

    private LocalDate fecha;
    private Estado estado;
    private Double total;
    private FormaPago formaPago;
    private DetallePedido detallePedido;
    private ArrayList<DetallePedido> detallesPedido = new ArrayList<>();

    public Pedido(LocalDate fecha, Estado estado, Double total, FormaPago formaPago, Long id, boolean eliminado, LocalDateTime createdAt) {
        super(id, eliminado, createdAt);
        this.fecha = fecha;
        this.estado = estado;
        this.total = total;
        this.formaPago = formaPago;
    }

    public void addDetallePedido(int cantidad, Double subtotal, Producto producto) {
        DetallePedido d = new DetallePedido(cantidad, subtotal, producto);

        detallesPedido.add(d);
    }

    public DetallePedido findeDetallePedidoByProducto(Producto p) {
        for (DetallePedido d : detallesPedido) {
            if (d.getProducto().equals(p)) {
                return d;
            }
        }
        return null;
    }

    public void deleteDetallePedidoByProducto(Producto p) {
        DetallePedido detalleEncontrado = findeDetallePedidoByProducto(p);
        if (detalleEncontrado != null) {
            detalleEncontrado.setEliminado(true);
        }
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Double getTotal() {
        return total;
    }

    public FormaPago getFormaPago() {
        return formaPago;
    }

    public void setFormaPago(FormaPago formaPago) {
        this.formaPago = formaPago;
    }

    @Override
    public void CalcularTotal() {
        for (DetallePedido d : detallesPedido) {
            total += d.getSubtotal();
        }
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Id: "+ id +"\n"
                +"Fecha: " + fecha +"\n" 
                +"Estado: " + estado +"\n"
                +"Total: " + total +"\n" 
                +"Forma de Pago: " + formaPago +"\n"
                +"Detalles de Pedido: " + detallesPedido.size()+"\n"
                +"Eliminado: "+ eliminado ;
    }
    
    
}
