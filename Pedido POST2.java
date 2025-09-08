import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {}
public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {}
