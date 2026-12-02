package app;
import dao.*;
import modelo.*;
import util.HibernateUtil;
public class Main {
 public static void main(String[] args) throws Exception {
  try {
   AlmacenOrmDAO orm=new AlmacenOrmDAO();
   Categoria c=orm.crearCategoria();
   AlmacenJdbcDAO jdbc=new AlmacenJdbcDAO();
   System.out.println("=== BLOQUE A: JDBC ===");
   jdbc.cargarLote(c.getId());
   System.out.println("J1="+jdbc.consultarStock("J1")+", J3="+jdbc.consultarStock("J3")+" (-1: no existe)");
   jdbc.moverStock("J1",5,2);
   System.out.println("Stock tras movimientos: "+jdbc.consultarStock("J1"));
   try { jdbc.moverStock("J1",10,999); }
   catch(java.sql.SQLException e){ System.out.println("Error esperado; stock conservado: "+jdbc.consultarStock("J1")); }
   System.out.println("=== BLOQUE B: Hibernate ===");
   orm.probarCiclo(c);
   for(Produto p:orm.filtrar(10)) System.out.println(p);
   System.out.println("Filtro por categoria y stock:");
   for(Produto p:orm.filtrarCategoria("Informatica",10)) System.out.println(p);
   try { System.out.println(orm.categoriasSinFetch().get(0).getProdutos().size()); }
   catch(org.hibernate.LazyInitializationException e){ System.out.println("Sin JOIN FETCH: coleccion LAZY no inicializada"); }
   System.out.println("Con JOIN FETCH:");
   for(Categoria cat:orm.categoriasConProdutos()) System.out.println(cat.getNome()+": "+cat.getProdutos());
  } finally {HibernateUtil.getFactory().close();}
 }

}
