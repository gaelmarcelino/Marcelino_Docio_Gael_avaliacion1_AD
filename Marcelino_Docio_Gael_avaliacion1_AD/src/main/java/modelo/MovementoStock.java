package modelo;
import jakarta.persistence.*;
@Entity
public class MovementoStock {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Enumerated(EnumType.STRING) private TipoMovemento tipo;
 private int cantidade;
 @ManyToOne(fetch=FetchType.LAZY) private Produto produto;
 public MovementoStock(){}
 public MovementoStock(TipoMovemento tipo,int cantidade,Produto produto){this.tipo=tipo;this.cantidade=cantidade;this.produto=produto;}
}
