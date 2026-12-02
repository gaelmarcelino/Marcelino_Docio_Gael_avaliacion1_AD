package modelo;
import jakarta.persistence.*;
import java.util.*;
@Entity
public class Categoria {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String nome;
 @OneToMany(mappedBy="categoria", cascade=CascadeType.ALL) private List<Produto> produtos=new ArrayList<>();
 public Categoria() {}
 public Categoria(String nome){this.nome=nome;}
 public Long getId(){return id;}
 public String getNome(){return nome;}
 public List<Produto> getProdutos(){return produtos;}
}
