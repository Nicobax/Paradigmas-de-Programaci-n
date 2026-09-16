public class EmpleadoBaseMasComision2 extends EmpleadoPorComision{
    protected double salarioBase; //salario base por semana

    //constructor con 6 argumentos
    public EmpleadoBaseMasComision2(String primerNombre, String apellidoPaterno, String nss, double comision, double montoVentas, double salarioBase){
        super(primerNombre, apellidoPaterno, nss, comision, montoVentas);
        if (salarioBase < 0.0)
            throw new IllegalArgumentException("El salario base debe ser >= 0.0");
        this.salarioBase = salarioBase;
    }

    public double getSalarioBase(){
        return salarioBase;
    }

    @Override
    public double ingresos(){
        return getSalarioBase() * super.ingresos();
    }

    //calcular los ingresos; sobrescribir el metodo ingresos de la superclase
    @Override
    public String toString(){
        return String.format("%s %s %s%n%s: %s%n%s: %.2f%n%s: %.2f%n%s: %.2f", "Empleado con salario base por comision", getPrimerNombre(), getApellidoPaterno(), "Número de seguro social", getNss(), "Ventas", getMontoVentas(), "Tarifa por comisión", getComision(), "Salario base", getSalarioBase());
    }
}
