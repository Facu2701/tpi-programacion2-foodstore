/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integrador.prog2;

import java.util.Scanner;

/**
 *
 * @author facus
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        
        do{
            System.out.println("=== SISTEMA DE PEDIDOS (FOOD STORE) ===");
            System.out.println("1. Categorias");
            System.out.println("2. Productos");
            System.out.println("3. Usuarios");
            System.out.println("4. Pedidos");
            System.out.println("0. Salir");
            
            opcion = sc.nextInt();
            
            switch (opcion){
                case 1 -> menuCategoria();
                case 2 -> menuProducto();
                case 3 -> menuUsuario();
                case 4 -> menuPedido();
                case 0 -> System.out.println("Saliendo del menu...");
                default -> System.out.println("Opcion invalida. Intente de nuevo");
            };  
        }while (opcion != 0);
    }
    
    private static void menuCategoria(){
        
    }
    
    private static void menuProducto(){
        
    }
    
    private static void menuUsuario(){
        
    }
    
    private static void menuPedido(){
        
    }
}
    
