package com.example.BaoziStore.controller;
import com.example.BaoziStore.Model.Produto;
import com.example.BaoziStore.repository.ProdutoRepository;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @GetMapping
    public List<Produto> lista(){
    return produtoRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Produto adicionar(@Valid @RequestBody Produto produto){
        produto.setId(null);
        return produtoRepository.save(produto);
    }

    @GetMapping("/{id}")
    public Produto buscar(@PathVariable Long id){
        return produtoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Produto nao encontrado"
                ));
    }

    @PutMapping("/{id}")
    public Produto editar(@PathVariable Long id, @Valid @RequestBody Produto dados) {
       Produto produto = buscar(id);
       produto.setNome(dados.getNome());
       produto.setPreco(dados.getPreco());
       produto.setEstoque(dados.getEstoque());
       return produtoRepository.save(produto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id){
        Produto produto = buscar(id);
        try {
            produtoRepository.delete(produto);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Produto tem pedidos e nao pode ser removido");
        }
    }

}
