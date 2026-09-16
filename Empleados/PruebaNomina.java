public class PruebaNomina {
    public static void main(String[] args) {
        EmpleadoAsalareado objEmpleadoAsalareado = new EmpleadoAsalareado("Lucia", "Segovia", "123456", 800.00);
        EmpleadoPorHoras objEmpleadoPorHoras = new EmpleadoPorHoras("Eduard", "Gomez", "456789", 50.5, 40);
        EmpleadoPorComision objEmpleadoPorComision = new EmpleadoPorComision("Francisco", "Del Monte", "123123", 0.6, 20000);
        EmpleadoBaseMasComision objEmpleadoBaseMasComision = new EmpleadoBaseMasComision("Jorge", "Gonzalez", "789456", 0.4, 10000, 300);

        //procesamiento de empleados por separado
        System.out.println("Empleado procesados por separado:");
        System.out.printf("%n%s%n%s: $%,.2f%n%n", objEmpleadoAsalareado, "Ingresos", objEmpleadoAsalareado.ingresos());
        System.out.printf("%n%s%n%s: $%,.2f%n%n", objEmpleadoPorHoras, "Ingresos", objEmpleadoPorHoras.ingresos());
        System.out.printf("%n%s%n%s: $%,.2f%n%n", objEmpleadoPorComision, "Ingresos", objEmpleadoPorComision.ingresos());
        System.out.printf("%n%s%n%s: $%,.2f%n%n", objEmpleadoBaseMasComision, "Ingresos", objEmpleadoBaseMasComision.ingresos());
    }
}