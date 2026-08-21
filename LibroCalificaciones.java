public class LibroCalificaciones{
    private String nombreDelCurso, nombreDelProfesor;
    private int horasCurso;

    public LibroCalificaciones(){
    }

    public LibroCalificaciones(String nombre, String Profesor, int horas){
        this.nombreDelCurso = nombre;
        this.nombreDelProfesor = Profesor;
        this.horasCurso = horas;
    }

    public void establecerParametrodelCurso(String nombre, String Profesor, int horas) {
        nombreDelCurso = nombre;
        nombreDelProfesor = Profesor;
        horasCurso = horas;
    }

    public void mostrarMensaje() {

    System.out.printf("Bienvenido al libro de calificaciones para %s\n", getNombreDelCurso());
    System.out.printf("El profesor asignado es %s\n", getNombreDelProfesor());
    System.out.printf("Tienes %d horas a la semana\n\n", getHorasCurso());
    }

    public String getNombreDelCurso() {
        return nombreDelCurso;
    }

    public void setNombreDelCurso(String nombreDelCurso) {
        this.nombreDelCurso = nombreDelCurso;
    }

    public String getNombreDelProfesor() {
        return nombreDelProfesor;
    }

    public void setNombreDelProfesor(String nombreDelProfesor) {
        this.nombreDelProfesor = nombreDelProfesor;
    }

    public int getHorasCurso() {
        return horasCurso;
    }

    public void setHorasCurso(int horasCurso) {
        this.horasCurso = horasCurso;
    }
}