public class EmpleadoAsalareado extends Empleado{
    private double salarioSemanal;

    public EmpleadoAsalareado(String primerNombre, String apellidoPaterno, String nss, double salarioSemanal){
        super(primerNombre, apellidoPaterno, nss);
        if(salarioSemanal < 0.0)
            throw new IllegalArgumentException("El salario semanal debe er >= que 0.0");
        this.salarioSemanal = salarioSemanal;
    }

    public void setSalarioSemanal(double salarioSemanal){
        if(salarioSemanal < 0.0)
            throw new IllegalArgumentException("El salario semanal debe er >= que 0.0");
        this.salarioSemanal = salarioSemanal;
    }

    public double getSalarioSemanal(){
        return salarioSemanal;
    }

    @Override
    public double ingresos(){
        return getSalarioSemanal();
    }

    @Override 
    public String toString(){
        return String.format("Empleado asalariado: %s%n%s: $%,.2f", super.toString(), "Salario semanal", getSalarioSemanal());
    }
}
