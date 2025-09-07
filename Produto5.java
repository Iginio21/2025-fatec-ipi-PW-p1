// Camada de Controller (API REST)
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService service;

    // POST - gravar produto
    @PostMapping
    public Produto salvar(@RequestBody Produto produto) {
        return service.salvar(produto);
    }

    // PUT - alterar produto
    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable Long id, @RequestBody Produto produto) {
        return service.atualizar(id, produto);
    }

    // DELETE - remover produto
    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id) {
        service.remover(id);
    }

    // GET - trazer por codigo um produto
    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // GET Listar - trazer lista de todos os produtos
    @GetMapping
    public List<Produto> listarTodos() {
        return service.listarTodos();
    }

    // GET Vitrine - trazer lista de produtos em destaque na vitrine
    @GetMapping("/vitrine")
    public List<Produto> listarVitrine() {
        return service.listarVitrine();
    }

    // GET Busca - trazer lista de produtos filtrando por um termo de busca
    @GetMapping("/buscar")
    public List<Produto> buscar(@RequestParam String termo) {
        return service.buscarPorTermo(termo);
    }
}
