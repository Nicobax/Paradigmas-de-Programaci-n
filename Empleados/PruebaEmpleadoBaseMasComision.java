public class PruebaEmpleadoBaseMasComision {
    public static void main(String[] args) {
        EmpleadoBaseMasComision esclavo = new EmpleadoBaseMasComision("Matias", "Gutierrez", "426-586", 0.4, 5000, 300);

        System.out.println("Informacion del esclavo obtenida por metodos establecidos");
        System.out.printf("%n%s %s%n", "El nombre del esclavo es:", esclavo.getPrimerNombre());
        System.out.printf("%s %s%n", "El apellido del esclavo es:", esclavo.getApellidoPaterno());
        System.out.printf("%s %s%n", "El número de seguro social del esclavo es:", esclavo.getNss());
        System.out.printf("%s %.2f%n", "Las ventas del esclavo son:", esclavo.getMontoVentas());
        System.out.printf("%s %.2f%n", "La tarifa de comision del esclavo es:", esclavo.getComision());
        System.out.printf("%s %.2f%n", "El salario base del esclavo es:", esclavo.getSalarioBase());

        //Esta es una actualizacion de los valores de ventas y comision
        esclavo.setSalarioBase(1000);

        System.out.printf("%n%s: %n", "Informacion actualizada del escalvo, obtenida por el metodo toString()");
    }
}
