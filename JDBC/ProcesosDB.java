package JDBC;
import java.sql.*;

public class ProcesosDB extends ConexionBD{
    protected PreparedStatement pstm = null;
    protected ResultSet rst = null;
    protected String sql = "";
    protected Alumno alumno;

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public void insertarRegistro() throws Exception{
        sql = "INSERT INTO alumnos (Cuenta, Paterno, Materno, Nombre, Direccion, Telefono, Licenciatura, Semestre) VALUES (?, ?, ?, ?, ?, ?, ?, ?)"; /* Tienen que coincidir con los atributos de la tabla */
        try{
            conn = obtenerConexion();
            pstm = conn.prepareStatement(sql);
            pstm.setInt(1, alumno.getCuenta());
            pstm.setString(2, alumno.getPaterno());
            pstm.setString(3, alumno.getMaterno());
            pstm.setString(4, alumno.getNombre());
            pstm.setString(5, alumno.getDireccion());
            pstm.setString(6, alumno.getTelefono());
            pstm.setString(7, alumno.getLicenciatura());
            pstm.setString(8, alumno.getSemestre());
            pstm.executeUpdate();
        }
        catch(SQLException sqle){
            System.out.println("Error al insertar los datos");
            sqle.printStackTrace();
        }
        finally{
            try{
                conn.close();
            }
            catch(SQLException sqle){
                System.out.println("Error al cerrar la conexion");
                sqle.printStackTrace();
            }
        }
    }
}
