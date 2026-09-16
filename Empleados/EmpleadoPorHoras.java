public class EmpleadoPorHoras extends Empleado{
    private double sueldo;
    private double horas;

    public EmpleadoPorHoras(String primerNombre, String apellidoPaterno, String nss, double sueldo, double horas){
        super(primerNombre, apellidoPaterno, nss);

        if(sueldo < 0.0)
            throw new IllegalArgumentException("El sueldo por horas debe ser >= 0.0");
        this.sueldo = sueldo;
        if((horas < 0.0) || (horas >168.0))
            throw new IllegalArgumentException("Las horas trabajadas deben ser >= 0.0 y <= 168");
        this.horas = horas;
    }

    public void setSueldo(double sueldo){
        if(sueldo < 0.0)
            throw new IllegalArgumentException("El sueldo por horas debe ser >= 0.0");
        this.sueldo = sueldo;
    }
    public double getSueldo(){
        return sueldo;
    }

    public void setHoras(double horas){
        if((horas < 0.0) || (horas >168.0))
            throw new IllegalArgumentException("Las horas trabajadas deben ser >= 0.0 y <= 168");
        this.horas = horas;
    }
    public double getHoras(){
        return horas;
    }

    @Override 
    public double ingresos(){
        if(getHoras() <= 40) // no hay oras extra
            return getHoras() * getSueldo();
        else
            return 40 * getHoras() + (getHoras() - 40) * getSueldo() * 1.5;
    }

    @Override 
    public String toString(){
        return String.format("Empleado por horas: %s%n%s: $%,.2f, %s: %.2f", super.toString(), "Sueldo por horas", getSueldo(), "total de horas trabajadas", getHoras());
    }
}
