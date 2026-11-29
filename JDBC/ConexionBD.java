package JDBC;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String USR = "root";
    final String PSWD = "";
    final String URLDB = "jdbc:mysql://localhost:3306/Alumnado?zeroDateTimeBehavior=CONVERT_TO_NULL";

    protected Connection conn = null;

    public Connection obtenerConexion() throws Exception{
        try{
        Class.forName(DRIVER);
        conn = DriverManager.getConnection(URLDB, USR, PSWD);
        }
        catch(ClassNotFoundException cnfe){
            conn = null;
            System.out.println("Error en el Driver");
            cnfe.printStackTrace();
        }
        catch(SQLException sqle){
            conn = null;
            System.out.println("Error al obtener la conexion");
            sqle.printStackTrace();
        }
        return conn;
    }
}
