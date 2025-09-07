// Camada de Repositório
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    
    // Buscar produtos em destaque
    List<Produto> findByDestaqueTrue();
    
    // Buscar produtos por termo no nome ou descrição
    List<Produto> findByNomeContainingIgnoreCaseOrDescricaoContainingIgnoreCase(String nome, String descricao);
}
