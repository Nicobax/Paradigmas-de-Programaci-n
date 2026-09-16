import java.util.Scanner;
public class PruebaLibroCalificaciones {
    public static void main (String [] args){
        Scanner entrada = new Scanner(System.in);
        
        LibroCalificaciones miLibroCalificaciones = new LibroCalificaciones();
        LibroCalificaciones miLibroCalificacionesIniciado = new LibroCalificaciones("Geometria Analitica", "Dora", 4);

        System.out.printf("Nombre inicial del curso: %s\nEl profesor es: %s\nLas horas a la semana son: %s\n", miLibroCalificacionesIniciado.getNombreDelCurso(), miLibroCalificacionesIniciado.getNombreDelProfesor(), miLibroCalificacionesIniciado.getHorasCurso());

        System.out.println("\nEscribe el nombre del curso: ");
        String nombreCursoIngresado = entrada.nextLine();
        System.out.println();
        System.out.println("Escribe el nombre del profesor asigando: ");
        String nombreProfesorIngresado = entrada.nextLine();
        System.out.println();
        System.out.println("Escribe las horas por semana del curso: ");
        int horasCurso = entrada.nextInt();
        System.out.println();

        miLibroCalificaciones.establecerParametrodelCurso(nombreCursoIngresado, nombreProfesorIngresado, horasCurso);
        miLibroCalificaciones.mostrarMensaje();
        entrada.nextLine();

        System.out.println("Datos del nuevo curso: ");

        System.out.println("Escribe el nombre del curso: ");
        nombreCursoIngresado = entrada.nextLine();
        System.out.println();
        System.out.println("Escribe el nombre del profesor asigando: ");
        nombreProfesorIngresado = entrada.nextLine();
        System.out.println();
        System.out.println("Escribe las horas por semana del curso: ");
        horasCurso = entrada.nextInt();
        System.out.println();

        miLibroCalificacionesIniciado.establecerParametrodelCurso(nombreCursoIngresado, nombreProfesorIngresado, horasCurso);
        miLibroCalificacionesIniciado.mostrarMensaje();
        entrada.close();
    }
}
