package Interfaces;

/* La superclase abstacta Empleado que implementa a PorPagar */
public abstract class Empleado implements PorPagar{
   private final String primerNombre;
   private final String apellidoPaterno;
   private final String numeroSeguroSocial;

   //Constructior
   public Empleado (String primerNombre, String apellidoPaterno, String numeroSeguroSocial){
    this.primerNombre = primerNombre;
    this.apellidoPaterno = apellidoPaterno;
    this.numeroSeguroSocial = numeroSeguroSocial;
   }

   //Devuelve el primer nombre
   public String getPrimerNombre(){
    return primerNombre;
   }

   //Devuelve el apellido paterno
   public String getApellidoPaterno(){
    return apellidoPaterno;
   }

   //Devuelve el numero dse seguro social
   public String getNumeroSeguroSocial(){
    return numeroSeguroSocial;
   }

   //Devuelve representacion String de un objeto Empleado
   @Override 
   public String toString(){
    return String.format("%s %s%nnumero de segruso socaial: %s",
        getPrimerNombre(), getApellidoPaterno(), getNumeroSeguroSocial());
   }

   /* Nota: Aqui no implementamos el metyodo getMontoPago de PorPagar, entonces esta clase debe declararse
   como abstract para evitar un error de compilacion */
} /* Fin de la clase abstracta Empleado */