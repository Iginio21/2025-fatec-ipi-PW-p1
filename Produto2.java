// Camada de Modelo (Entidade)
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "produtos")
@Data   // Lombok gera getters, setters, toString, equals, hashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Produto {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    private String descricao;
    private Double preco;
    private Boolean destaque; // se vai aparecer na vitrine
}
