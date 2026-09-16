public class EmpleadoBaseMasComision extends EmpleadoPorComision{
    private double salarioBase;

    public EmpleadoBaseMasComision(String primerNombre, String apellidoPaterno, String nss, double comision, double montoVentas, double salarioBase){
        super(primerNombre, apellidoPaterno, nss, comision, montoVentas);
        if (montoVentas < 0.0)
            throw new IllegalArgumentException("Las ventas deben ser >= 0.0");
        if (comision <= 0.0 || comision >= 1.0)
            throw new IllegalArgumentException("La comisión debe ser > 0.0 y < 1");
        if (salarioBase < 0.0)
            throw new IllegalArgumentException("El salario base debe ser >= 0.0");
        this.salarioBase = salarioBase;
    }

    public double getSalarioBase(){
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase){
        if (salarioBase < 0.0)
            throw new IllegalArgumentException("El salario base debe ser >= 0.0");
        this.salarioBase = salarioBase;
    }

    @Override
    public double ingresos(){
        return salarioBase + (getComision() * getMontoVentas());
    }

    @Override
    public String toString(){
        return String.format("%s: %s%n%s: %.2f", "Empleado con salario base más comision", super.toString(), "Salario base", getSalarioBase());
    }
}
