package modelo;
import jakarta.persistence.*;
import java.util.*;
@Entity
public class Produto {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(unique=true, nullable=false) private String codigo;
 private String nome;
 private int stock;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="categoria_id") private Categoria categoria;
 @OneToMany(mappedBy="produto",cascade=CascadeType.ALL) private List<MovementoStock> movementos=new ArrayList<>();
 public Produto(){}
 public Produto(String codigo,String nome,int stock,Categoria categoria){this.codigo=codigo;this.nome=nome;this.stock=stock;this.categoria=categoria;}
 public Long getId(){return id;}
 public String getNome(){return nome;}
 public int getStock(){return stock;}
 public void setStock(int stock){this.stock=stock;}
 public String toString(){return codigo+" - "+nome+" - stock: "+stock;}
}
