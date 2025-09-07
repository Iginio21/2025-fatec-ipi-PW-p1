// Camada de Serviço
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository repository;

    public Produto salvar(Produto produto) {
        return repository.save(produto);
    }

    public Produto atualizar(Long id, Produto produto) {
        Produto existente = repository.findById(id).orElseThrow();
        existente.setNome(produto.getNome());
        existente.setDescricao(produto.getDescricao());
        existente.setPreco(produto.getPreco());
        existente.setDestaque(produto.getDestaque());
        return repository.save(existente);
    }

    public void remover(Long id) {
        repository.deleteById(id);
    }

    public Produto buscarPorId(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    public List<Produto> listarVitrine() {
        return repository.findByDestaqueTrue();
    }

    public List<Produto> buscarPorTermo(String termo) {
        return repository.findByNomeContainingIgnoreCaseOrDescricaoContainingIgnoreCase(termo, termo);
    }
}
