package util;
import java.sql.*;
import org.hibernate.cfg.Configuration;
public class Conexion {
 public static Connection abrir() throws SQLException {
  // Usamos la misma configuracion que Hibernate.
  Configuration config = new Configuration().configure();
  return DriverManager.getConnection(
   config.getProperty("hibernate.connection.url"),
   config.getProperty("hibernate.connection.username"),
   config.getProperty("hibernate.connection.password"));
 }
}
