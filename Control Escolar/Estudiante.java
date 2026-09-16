import java.time.LocalDate;
import java.util.Scanner;

public class Estudiante extends Persona{
    protected double promCalif;
    protected int id;
    protected String carrera;
    protected String titulo;
    protected int añoGraduacion;

    public Estudiante(){
        super();
    }

    public Estudiante(String nombre, String apellidoPaterno, String apellidoMaterno, LocalDate fechaNacimiento, int id, double promCalif, String carrera, String titulo, int añoGraduacion) {
        super(nombre, apellidoPaterno, apellidoMaterno, fechaNacimiento);
        this.id = id;
        this.promCalif = promCalif;
        this.carrera = carrera;
        this.titulo = titulo;
        this.añoGraduacion = añoGraduacion;
    }

    public void parametros(String nombre, String apellidoPaterno, String apellidoMaterno, LocalDate fechaNacimiento, int id, String carrera, String titulo, int añoGraduacion){
        this.nombre = nombre;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.fechaNacimiento = fechaNacimiento;
        this.id = id;
        this.carrera = carrera;
        this.titulo = titulo;
        this.añoGraduacion = añoGraduacion;
    }

    public double getPromCalif() {
        return promCalif;
    }
    public void setPromCalif(double promCalif) {
        this.promCalif = promCalif;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getCarrera() {
        return carrera;
    }
    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public int getAñoGraduacion() {
        return añoGraduacion;
    }
    public void setAñoGraduacion(int añoGraduacion) {
        this.añoGraduacion = añoGraduacion;
    }

    public String nuevaCarrera(String carrera, String titulo, Scanner entrada){
        System.out.println("\n¿Quieres cambiar de carrera? (si/no): ");
        String respuesta = entrada.next().toLowerCase();
        if (respuesta.equals("si")) {
            System.out.println("\nEscribe la nueva carrera: ");
            entrada.nextLine();
            String nuevaCarrera = entrada.nextLine();
            System.out.println("\nEscribe el nuevo título: ");
            this.titulo = entrada.nextLine();
            System.out.println();
            return nuevaCarrera;
        } else{
            System.out.println();
            return carrera;
        }
    }

    public double calcularPromedio(double promCalif, Scanner entrada){
        double suma = 0.0;
        System.out.println();
        System.out.println("Ingresa el numero de calificaciones");
        int numeroMaterias = entrada.nextInt();
        System.out.println();

        String [] calificaciones = new String[numeroMaterias];
        for (int i = 0; i < calificaciones.length; i++) {
            System.out.println("Escribe la letra de su calificacion: ");
            calificaciones[i] = entrada.next().toUpperCase();
            System.out.println();
        }

        for (String calificacion : calificaciones) {
            switch (calificacion) {
                case "A" -> suma += 4;
                case "A-" -> suma += 3.67;
                case "B+" -> suma += 3.33;
                case "B" -> suma += 3;
                case "B-" -> suma += 2.67;
                case "C+" -> suma += 2.33;
                case "C" -> suma += 2;
                case "D" -> suma += 1;
                case "F" -> suma += 0;
                default  -> System.out.println("Calificacion invalida: " + calificacion);
            }
        }

        double promedio = suma / calificaciones.length;
        return promedio;
    }

    @Override
    public String toString(){
        return String.format("%s: %s%n%s: %s%n%s: %d %n%s: %s%n%s: %s%n%s: %d", "Estudiante", getNombreCompleto(), "Fecha de nacimiento", getFechaNacimiento(), "ID del estudiante", getId(), "Carrera", getCarrera(), "Titulo", getTitulo(), "Año de graduacion", getAñoGraduacion());
    }
}