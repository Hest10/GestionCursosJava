package DAOImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class Conexion {	
    private static final String URL = "jdbc:mysql://localhost:3306/dbunt2?useUnicode=true&characterEncoding=UTF-8&characterSetResults=UTF-8&connectionCollation=utf8_general_ci";
    private static final String USER = "root";    
    private static final String PASS = "root"; 
    static {    	
        try {
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static Connection abrir() throws SQLException {    	
        Connection connection = DriverManager.getConnection(URL, USER, PASS);       
        try (Statement statement = connection.createStatement()) {        
            statement.execute("SET NAMES utf8");            
        } catch (SQLException e) {    	
            try { 
            	connection.close(); 
            } catch (SQLException ignored) { }
            throw e;
        }
        return connection;
    }
}
