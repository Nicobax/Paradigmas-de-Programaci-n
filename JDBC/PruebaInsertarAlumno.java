package JDBC;
import java.util.Scanner;

public class PruebaInsertarAlumno {
    public static void main (String [] args){
        Alumno alumno = new Alumno();
        ProcesosDB procesoInsertar = new ProcesosDB();
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese los datos del alumno a registrar");
        System.out.print("Cuenta: ");
        alumno.setCuenta(sc.nextInt());
        sc.nextLine();
        System.out.print("Apellido Paterno: ");
        alumno.setPaterno(sc.nextLine());
        System.out.println("Apellido Materno: ");
        alumno.setMaterno(sc.nextLine());
        System.out.println("Nombre: ");
        alumno.setNombre(sc.nextLine());
        System.out.println("Direccion: ");
        alumno.setDireccion(sc.nextLine());
        System.out.println("Telefono: ");
        alumno.setTelefono(sc.nextLine());
        System.out.println("Licenciatura: ");
        alumno.setLicenciatura(sc.nextLine());
        System.out.println("Semestre: ");
        alumno.setSemestre(sc.nextLine());

        try{
            procesoInsertar.setAlumno(alumno);
            procesoInsertar.insertarRegistro();
            System.out.println("Registro insertado correctamente");
        }
        catch(Exception e){
            System.out.println("Error al insertar el registro");
            e.printStackTrace();
        }
        finally{
            sc.close();
        }
    }
}
