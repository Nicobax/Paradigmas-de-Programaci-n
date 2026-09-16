public abstract class Empleado {
    private final String primerNombre;
    private final String apellidoPaterno;
    private final String nss;

    public Empleado(String primerNombre, String apellidoPaterno, String nss){
        this.primerNombre = primerNombre;
        this.apellidoPaterno = apellidoPaterno;
        this.nss = nss;
    }

    public String getPrimerNombre(){
        return primerNombre;
    }

    public String getApellidoPaterno(){
        return apellidoPaterno;
    }

    public String getNss(){
        return nss;
    }

    @Override 
    public String toString(){
        return String.format("%s %s%nnumero de seguro social: %s", getPrimerNombre(), getApellidoPaterno(), getNss());
    }

    //metodo abstracto
    public abstract double ingresos();
}