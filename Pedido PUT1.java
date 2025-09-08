import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private JavaMailSender mailSender;

    public Pedido salvarPedido(Pedido pedido) {
        Pedido saved = pedidoRepository.save(pedido);

        // enviar email de confirmação
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(pedido.getClienteEmail());
        message.setSubject("Confirmação de Pedido");
        message.setText("Seu pedido nº " + saved.getId() + " foi registrado com sucesso!");
        mailSender.send(message);

        return saved;
    }

    public Optional<Pedido> atualizarPedido(Long id, Pedido pedidoAtualizado) {
        return pedidoRepository.findById(id).map(p -> {
            p.setClienteEmail(pedidoAtualizado.getClienteEmail());
            p.setItens(pedidoAtualizado.getItens());
            return pedidoRepository.save(p);
        });
    }

    public void removerPedido(Long id) {
        pedidoRepository.deleteById(id);
    }
}
