package dao;
import java.sql.*;
import util.Conexion;
public class AlmacenJdbcDAO {
 public void cargarLote(long categoriaId) throws SQLException {
  String sql="INSERT INTO Produto(codigo,nome,stock,categoria_id) VALUES (?,?,?,?)";
  try(Connection con=Conexion.abrir(); PreparedStatement ps=con.prepareStatement(sql)){
   con.setAutoCommit(false);
   try {
    for(int i=1;i<=2;i++){
     ps.setString(1,"J"+i); ps.setString(2,"Produto "+i); ps.setInt(3,10); ps.setLong(4,categoriaId); ps.addBatch();
    }
    System.out.println(sql); ps.executeBatch();
    Savepoint punto=con.setSavepoint();
    try {
     ps.setString(1,"J3"); ps.setString(2,"Temporal"); ps.setInt(3,5); ps.setLong(4,categoriaId); ps.executeUpdate();
     ps.setString(1,"J1"); ps.setString(2,"Duplicado"); ps.setInt(3,5); ps.setLong(4,categoriaId); ps.executeUpdate();
    } catch(SQLException e){con.rollback(punto); System.out.println("ROLLBACK al savepoint: "+e.getMessage());}
    con.commit(); System.out.println("COMMIT");
   } catch(SQLException e){con.rollback(); throw e;}
  }
 }

 public int consultarStock(String codigo) throws SQLException {
  try (Connection con=Conexion.abrir(); PreparedStatement ps=con.prepareStatement("SELECT stock FROM Produto WHERE codigo=?")) {
   ps.setString(1,codigo);
   try(ResultSet rs=ps.executeQuery()){ return rs.next()?rs.getInt(1):-1; }
  }
 }

 // Actualiza el stock y guarda los movimientos en una sola transaccion.
 public void moverStock(String codigo, int entrada, int salida) throws SQLException {
  try(Connection con=Conexion.abrir()) {
   con.setAutoCommit(false);
   try(PreparedStatement stock=con.prepareStatement("UPDATE Produto SET stock=stock+? WHERE codigo=? AND stock+?>=0");
       PreparedStatement mov=con.prepareStatement("INSERT INTO MovementoStock(tipo,cantidade,produto_id) SELECT ?,?,id FROM Produto WHERE codigo=?")) {
    if(entrada<=0 || salida<=0) throw new SQLException("Cantidad invalida");
    for(int cambio : new int[]{entrada,-salida}) {
     stock.setInt(1,cambio); stock.setString(2,codigo); stock.setInt(3,cambio);
     if(stock.executeUpdate()!=1) throw new SQLException("Producto inexistente o stock insuficiente");
     mov.setString(1,cambio>0?"ENTRADA":"SAIDA"); mov.setInt(2,Math.abs(cambio)); mov.setString(3,codigo);
     mov.addBatch();
    }
    mov.executeBatch(); con.commit();
    System.out.println("COMMIT de movimientos");
   } catch(SQLException e) { con.rollback(); System.out.println("ROLLBACK completo: "+e.getMessage()); throw e; }
  }
 }
}
