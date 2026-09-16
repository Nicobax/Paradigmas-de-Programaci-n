import java.time.LocalDate;
import java.util.Scanner;

public class PruebaEstudiante {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Estudiante estudiante = new Estudiante();
        Estudiante estudianteIniciado = new Estudiante("Nicolas", "Romero", "Gonzalez", LocalDate.of(2005, 6, 15), 2425364, 9.5, "Sistemas Computacionales", "Ingeniero", 2027);

        System.out.println("Información del estudiante inicializado:");
        System.out.printf("Nombre del estudiante: %s\nApellido Paterno: %s\nApellido Materno: %s\nFecha de nacimiento: %s\nID del estudiante: %d\nPromedio de calificaciones: %.2f\nCarrera: %s\nTitulo: %s\nAño de graduacion: %d\n", estudianteIniciado.getNombre(), estudianteIniciado.getApellidoPaterno(), estudianteIniciado.getApellidoMaterno(), estudianteIniciado.getFechaNacimiento(), estudianteIniciado.getId(), estudianteIniciado.getPromCalif(), estudianteIniciado.getCarrera(), estudianteIniciado.getTitulo(), estudianteIniciado.getAñoGraduacion());

        System.out.println("\nEscribe el nombre del estudiante: ");
        String nombre = entrada.nextLine();
        System.out.println();
        System.out.println("Escribe el apellido paterno: ");
        String apellidoPaterno = entrada.nextLine();
        System.out.println();
        System.out.println("Escribe el apellido materno: ");
        String apellidoMaterno = entrada.nextLine();
        System.out.println();
        System.out.println("Escribe la fecha de nacimiento (formato: yyyy-MM-dd): ");
        String fechaNacimiento = entrada.nextLine();
        System.out.println();
        System.out.println("Escribe el ID del estudiante: ");
        int id = entrada.nextInt();
        entrada.nextLine();
        System.out.println();
        System.out.println("Escribe la carrera: ");
        String carrera = entrada.nextLine();
        System.out.println();
        System.out.println("Escribe el titulo: ");
        String titulo = entrada.nextLine();
        System.out.println();
        System.out.println("Escribe el año de graduacion: ");
        int añoGraduacion = entrada.nextInt();

        estudiante.parametros(nombre, apellidoPaterno, apellidoMaterno, LocalDate.parse(fechaNacimiento), id, carrera, titulo, añoGraduacion);
        entrada.nextLine();

        estudianteIniciado.toString();
        double promedioCalculado = estudiante.calcularPromedio(estudiante.getPromCalif(), entrada);
        System.out.printf("Información del estudiante:\n%s\n", estudiante.toString());
        System.out.printf("Promedio de calificaciones: %.2f\n", promedioCalculado);

        String nuevaCarrera = estudiante.nuevaCarrera(estudiante.getCarrera(), estudiante.getTitulo(), entrada);
        estudiante.parametros(nombre, apellidoPaterno, apellidoMaterno, LocalDate.parse(fechaNacimiento), id, nuevaCarrera, estudiante.getTitulo(), añoGraduacion);
        
        System.out.printf("Información del estudiante:\n%s\n", estudiante.toString());
        System.out.printf("Promedio de calificaciones: %.2f\n", promedioCalculado);
        System.out.println("Fin del programa.");
        entrada.close();
    }
}
