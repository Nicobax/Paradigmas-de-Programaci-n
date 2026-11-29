package Interfaces;

/* La clase EmpleadoAsalariado que implementa la interfaz PorPagar */
/* Metodo getMontoPago */
public class EmpleadoAsalariado extends Empleado {
    private double salarioSemanal;

    /* Constructor */
    public EmpleadoAsalariado (String primerNombre, String apellidoPaterno, String numeroSeguroSocial, double salarioSemanal){
        super(primerNombre, apellidoPaterno, numeroSeguroSocial);

        if(salarioSemanal < 0.0)
            throw new IllegalArgumentException("El salario semanal debe ser >= 0.0");
        this.salarioSemanal = salarioSemanal;
    }

    /* Establece el salario */
    public void establecerSalarioSemanal(double salarioSemanal){
        if(salarioSemanal < 0.0)
            throw new IllegalArgumentException("El slario semanal debe ser >= 0.0");
        this.salarioSemanal = salarioSemanal;
    }

    /* Devuelve el salario */
    public double getSalarioSemanal(){
        return salarioSemanal;
    }

    /* Calcula los ingresos; implementa el metodo de la interfaz PorPagar
    que era abstracto en la superclase Empleado */
    @Override 
    public double getMontoPago(){
        return getSalarioSemanal();
    }

    /* Devuelve la representacion String de un objeto EmpleadoAsalariado */
    @Override 
    public String toString(){
        return String.format("Empleado asalariado: %s%n%s: $%,.2",
            super.toString(), "salario semanal", getSalarioSemanal());
    }
} /* Fin de la clase EmpleadoAsalariado */
