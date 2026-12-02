package dao;
import modelo.*;
import util.HibernateUtil;
import org.hibernate.*;
import java.util.List;
public class AlmacenOrmDAO {
 public Categoria crearCategoria(){
  Categoria c=new Categoria("Informatica");
  try(Session s=HibernateUtil.getFactory().openSession()){
   Transaction t=s.beginTransaction(); s.persist(c); t.commit();
  } return c;
 }
 public void probarCiclo(Categoria c){
  Produto p=new Produto("H1","Teclado",20,c); // Transient
  System.out.println("Transient: id="+p.getId());
  try(Session s=HibernateUtil.getFactory().openSession()){
   Transaction t=s.beginTransaction(); s.persist(p); // Persistent
   System.out.println("Persistent: "+s.contains(p));
   s.persist(new MovementoStock(TipoMovemento.ENTRADA,20,p)); t.commit();
  }
  System.out.println("Detached: sesion cerrada");
  p.setStock(25); // Detached
  try(Session s=HibernateUtil.getFactory().openSession()){
   Transaction t=s.beginTransaction(); Produto gestionado=s.merge(p);
   System.out.println("merge: gestionado="+s.contains(gestionado)+", original="+s.contains(p));
   t.commit();
  }
 }
 public List<Produto> filtrar(int minimo){
  try(Session s=HibernateUtil.getFactory().openSession()){
   return s.createQuery("from Produto p where p.stock >= :minimo",Produto.class).setParameter("minimo",minimo).list();
  }
 }
 public List<Categoria> categoriasConProdutos(){
  try(Session s=HibernateUtil.getFactory().openSession()){
   return s.createQuery("select distinct c from Categoria c left join fetch c.produtos",Categoria.class).list();
  }
 }

 public List<Produto> filtrarCategoria(String nome,int minimo){
  try(Session s=HibernateUtil.getFactory().openSession()){
   return s.createQuery("from Produto p where p.categoria.nome = :nome and p.stock >= :minimo",Produto.class)
    .setParameter("nome",nome).setParameter("minimo",minimo).list();
  }
 }
 public List<Categoria> categoriasSinFetch(){
  try(Session s=HibernateUtil.getFactory().openSession()){
   return s.createQuery("from Categoria",Categoria.class).list();
  }
 }
}
