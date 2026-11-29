package Interfaces;

/* Programa de prueba de la interfaz PorPagar que procesa objetos */
/* Factura y Empleado mediante el polimorfismo */
public class PruebaInterfazPorPagar {
    public static void main (String [] args){
        /* Crea arreglo PorPagar con cuatro elementos */
        PorPagar[] objetosPorPagar = new PorPagar[4];

        /* Llena el arreglo con objetos que implementan la interfaz PorPagar */
        objetosPorPagar[0] = new Factura("B1234", "asiento", 2, 375.00);
        objetosPorPagar[1] = new Factura("56789", "llanta", 4, 79.95);
        objetosPorPagar[2] = new EmpleadoAsalariado("Jhon", "Smith", "111-11-1111", 800.00);
        objetosPorPagar[3] = new EmpleadoAsalariado("Lisa", "Barns", "888-88-8888", 1200.00);
    }
}
