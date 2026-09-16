public class PruebaEmpleadoPorComision{
    public static void main (String [] args){
        EmpleadoPorComision objEmpleado = new EmpleadoPorComision("Rigoberto", "Pacheco", "124-658", 0.5, 5000);

        System.out.println("Informacion del empleado obtenida por metodos establecidos");
        System.out.printf("%n%s %s%n", "El nombre del empleado es:", objEmpleado.getPrimerNombre());
        System.out.printf("%s %s%n", "El apellido del empleado es:", objEmpleado.getApellidoPaterno());
        System.out.printf("%s %s%n", "El número de seguro social del empleado es:", objEmpleado.getNss());
        System.out.printf("%s %.2f%n", "Las ventas del empleado son:", objEmpleado.getMontoVentas());
        System.out.printf("%s %.2f%n", "La tarifa de comision del empleado es:", objEmpleado.getComision());

        //Esta es una actualizacion de los valores de ventas y comision
        objEmpleado.setMontoVentas(8000);
        objEmpleado.setComision(0.6);

        System.out.printf("%n%s: %n%n%s%n", "Informacion actualizada del empleado, obtenida por el metodo toString()", objEmpleado);
    }
}
