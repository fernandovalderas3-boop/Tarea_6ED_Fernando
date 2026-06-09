/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fernandovmtarea6;

/**
 *
 * @author valderas2001
 */
public class Tarea6EDClase {
    public void aplicarDescuento(double precioProducto, int numProductos){     double total;
    if(numProductos>3)
        precioProducto-=5;
            if (numProductos!=0){
            total = precioProducto*Descuento_Mayor_Tres;
            System.out.println("El total a pagar es:"+total);
            System.out.println("Enviado");
        }else {
            total = precioProducto*Descuento_Base;
            System.out.println("El total a pagar es:"+total);
            System.out.println("Enviado");
        }   

    }
    private static final double Descuento_Base = 0.95;
    private static final double Descuento_Mayor_Tres = 0.8;
}
    

