package com.example.BaoziStore.controller;
import com.example.BaoziStore.Model.Pedido;
import com.example.BaoziStore.dto.PedidoRequest;
import com.example.BaoziStore.Model.Cliente;
import com.example.BaoziStore.Model.Produto;
import com.example.BaoziStore.repository.ClienteRepository;
import com.example.BaoziStore.repository.PedidoRepository;
import com.example.BaoziStore.repository.ProdutoRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoController(PedidoRepository pedidoRepository,
                            ClienteRepository clienteRepository,
                            ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pedido adicionar(@Valid @RequestBody PedidoRequest request) {
        Cliente cliente = clienteRepository.findById(request.clienteId())
                .orElseThrow(() -> new  ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Cliente nao encontrado"));
        Produto produto = produtoRepository.findById(request.produtoId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Produto nao encontrado"));

        if (!produto.getEstoque()) {
            throw new ResponseStatusException(
                    HttpStatus.UNPROCESSABLE_ENTITY, "Estoque insuficiente");
        }

        Pedido pedido = new Pedido();
        pedido.setProduto(produto);
        pedido.setQuantidade(request.quantidade());
        pedido.setCliente(cliente);
        return pedidoRepository.save(pedido);
    }

    @GetMapping
    public List<Pedido> listar() {

        return pedidoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Pedido buscar(@PathVariable Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pedido nao encontrado"));
    }
    @PutMapping("/{id}")
    public Pedido editar(@PathVariable Long id, @Valid @RequestBody PedidoRequest request) {
        Pedido pedido = buscar(id);
        return pedidoRepository.save(montar(pedido, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        pedidoRepository.delete(buscar(id));
    }

    private Pedido montar(Pedido pedido, PedidoRequest request) {
        Cliente cliente = clienteRepository.findById(request.clienteId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Cliente nao encontrado"));
        Produto produto = produtoRepository.findById(request.produtoId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Produto nao encontrado"));

        if (!produto.getEstoque()) {
            throw new ResponseStatusException(
                    HttpStatus.UNPROCESSABLE_ENTITY, "Produto sem estoque");
        }

        pedido.setCliente(cliente);
        pedido.setProduto(produto);
        pedido.setQuantidade(request.quantidade());
        return pedido;
    }
}



















