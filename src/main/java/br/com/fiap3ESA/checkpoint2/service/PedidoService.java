package br.com.fiap3ESA.checkpoint2.service;

import br.com.fiap3ESA.checkpoint2.model.Pedido;
import br.com.fiap3ESA.checkpoint2.repository.PedidoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    // CREATE
    public Pedido criarPedido(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    // READ ALL
    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    // READ BY ID
    public Pedido buscarPedidoPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Pedido não encontrado. ID: " + id));
    }

    // UPDATE
    public Pedido atualizarPedido(Long id, Pedido pedido) {
        return pedidoRepository.findById(id)
                .map(pedidoExistente -> {
                    pedidoExistente.setClienteNome(pedido.getClienteNome());
                    pedidoExistente.setValorTotal(pedido.getValorTotal());
                    pedidoExistente.setDataPedido(pedido.getDataPedido());
                    return pedidoRepository.save(pedidoExistente);
                })
                .orElseThrow(() -> new EntityNotFoundException(
                        "Pedido não encontrado. ID: " + id));
    }

    // DELETE
    public void deletarPedido(Long id) {
        try {
            pedidoRepository.deleteById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new EntityNotFoundException(
                    "Pedido não encontrado. ID: " + id);
        }
    }
}
