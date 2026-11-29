package Interfaces;

/* La clase Factura implementa a PorPagar */
public class Factura implements PorPagar{
    private final String numeroPieza;
    private final String descripcionPieza;
    private int cantidad;
    private double precioPorArticulo;

    /* constructor */
    public Factura(String numeroPieza, String descripcionPieza, int cantidad, double precioPorArticulo){
        if(cantidad < 0) /* Validad la cantidad */
        throw new IllegalArgumentException("Cantidad debe ser >= 0");
        if(precioPorArticulo < 0.0) /* Calida el precio por articulo */
        throw new IllegalArgumentException("El precio por articulo dbe ser >= 0");

        this.cantidad = cantidad;
        this.numeroPieza = numeroPieza;
        this.descripcionPieza = descripcionPieza;
        this.precioPorArticulo = precioPorArticulo;
    }

    /* Obtiene el numero de pieza */
    public String getNumeroPieza(){
        return numeroPieza;
    }

    /* Obtiene la descripcion */
    public String getDescripcionPieza(){
        return descripcionPieza;
    }

    /* Establece la cantidad */
    public void setCantidad(int cantidad){
        if(cantidad < 0)
            throw new IllegalArgumentException("Cantidad debe ser >= 0");
        this.cantidad = cantidad;
    }

    /* Obtener cantidad */
    public int getCantidad(){
        return cantidad;
    }

    /* Establece el precio del articulo */
    public void setPrecioPorArticulo(double precioPorArticulo){
        if(precioPorArticulo < 0.0)
            throw new IllegalArgumentException("El precio por articulo debe ser >= 0");
        this.precioPorArticulo = precioPorArticulo;
    }

    /* Obtiene el precio por articulo */
    public double getPrecioPorArticulo(){
        return precioPorArticulo;
    }

    /* Devuelve representacion String de un objeto Factura */
    @Override
    public String toString(){
        return String.format("%s: %n%s: %s (%s) %n%s: %d %n%s: $%,.2f",
            "factura", "numero de pieza", getNumeroPieza(), getDescripcionPieza(), "cantidad", getCantidad(), "precio por articulo", getPrecioPorArticulo());
    }
    @Override 
    public double getMontoPago(){
        return getCantidad() * getPrecioPorArticulo();
    }
}
