public class EmpleadoPorComision extends Empleado{
    protected double comision;
    protected double montoVentas;

    public EmpleadoPorComision(String primerNombre, String apellidoPaterno, String nss, double comision, double montoVentas){

        //Llamada Explicita al contructor Empleado
        super(primerNombre, apellidoPaterno, nss);
        this.comision = comision;
        this.montoVentas = montoVentas;
    }

    public double getComision(){
        return comision;
    }
    public void setComision(double comision){
        if(comision <= 0.0 || comision >= 1.0)
            throw new IllegalArgumentException("La tarifa de comision debe ser > 0.0 y < 1.0");
        this.comision = comision;
    }
    public double getMontoVentas(){
        return montoVentas;
    }
    public void setMontoVentas(double montoVentas){
        if(montoVentas < 0.0)
            throw new IllegalArgumentException("Las ventas deben ser >= 0");
        this.montoVentas = montoVentas;
    }

    @Override
    public double ingresos(){
        return getComision() * getMontoVentas();
    }

    //devolver la representacion Strinfg de onjeto EmpleadoPorComision 
    @Override
    public String toString(){
        return String.format("%s: %s%n%s: %.2f%n%s: %.2f", "Empleado por Comision", super.toString(), "Ventas", getMontoVentas(), "Tarifa por comisión", getComision());
    }
}