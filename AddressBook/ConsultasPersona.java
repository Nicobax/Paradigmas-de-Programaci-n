package AddressBook;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConsultasPersona {
    private static final String URL = "jdbc:mysql://localhost:3306/addressbook";
    private static final String USER = "Nicobax";
    private static final String PASSWORD = "Cesar2019";

    private Connection conexion;
    private PreparedStatement seleccionaTodasLasPersonas;
    private PreparedStatement seleccionaPersonaPorApellido;
    private PreparedStatement insertarNuevaPersona;

    public ConsultasPersona(){
        try {
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            seleccionaTodasLasPersonas = conexion.prepareStatement("SELECT * FROM contactos");
            seleccionaPersonaPorApellido = conexion.prepareStatement("SELECT * FROM contactos WHERE apellidos = ?");
            insertarNuevaPersona = conexion.prepareStatement("INSERT INTO contactos (nombre, apellidos, email, telefono) VALUES (?, ?, ?, ?)");
        } catch (SQLException e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    public List<Persona> obtenerTodasLasPersonas() {
        List<Persona> resultados = null;
        ResultSet conjuntoResultados = null;
        try{
            conjuntoResultados = seleccionaTodasLasPersonas.executeQuery();
            resultados = new ArrayList<Persona>();
            while(conjuntoResultados.next()){
                resultados.add(new Persona(
                        conjuntoResultados.getInt("idDireccion"),
                        conjuntoResultados.getString("nombre"),
                        conjuntoResultados.getString("apellidos"),
                        conjuntoResultados.getString("email"),
                        conjuntoResultados.getString("telefono")
                ));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                conjuntoResultados.close();
            } catch (SQLException e) {
                e.printStackTrace();
                cerrar();
            }
        }
        return resultados;
    }

    public List<Persona> obtenerPersonaPorApellido(String apellido) {
        List<Persona> resultados = null;
        ResultSet conjuntoResultados = null;
        try{
            seleccionaPersonaPorApellido.setString(1, apellido);
            conjuntoResultados = seleccionaPersonaPorApellido.executeQuery();
            resultados = new ArrayList<Persona>();
            while(conjuntoResultados.next()){
                resultados.add(new Persona(
                        conjuntoResultados.getInt("idDireccion"),
                        conjuntoResultados.getString("nombre"),
                        conjuntoResultados.getString("apellidos"),
                        conjuntoResultados.getString("email"),
                        conjuntoResultados.getString("telefono")
                ));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                conjuntoResultados.close();
            } catch (SQLException e) {
                e.printStackTrace();
                cerrar();
            }
        }
        return resultados;
    }

    public int agregarPersona(String nomb, String apell, String email, String tel) {
        int resultado = 0;
        try {
            insertarNuevaPersona.setString(1, nomb);
            insertarNuevaPersona.setString(2, apell);
            insertarNuevaPersona.setString(3, email);
            insertarNuevaPersona.setString(4, tel);
            resultado = insertarNuevaPersona.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            cerrar();
        }
        return resultado;
    }

    public void cerrar() {
        try {
            if (seleccionaTodasLasPersonas != null) {
                seleccionaTodasLasPersonas.close();
            }
            if (seleccionaPersonaPorApellido != null) {
                seleccionaPersonaPorApellido.close();
            }
            if (insertarNuevaPersona != null) {
                insertarNuevaPersona.close();
            }
            if (conexion != null) {
                conexion.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
