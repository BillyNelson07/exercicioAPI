package com.example.produtosAPI.controller;


import com.example.produtosAPI.model.Produto;
import com.example.produtosAPI.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("produtos")
public class ProdutoController {

    private ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @GetMapping("{id}")
    public Produto buscarProduto(@PathVariable("id") String id){
        return produtoRepository.findById(id).orElse(null);
    };

    @PostMapping
    public Produto salvarProduto(@RequestBody Produto produto){
        System.out.println("Produto " + produto);

        var id = UUID.randomUUID().toString();
        produto.setId(id);

        produtoRepository.save(produto);
        return produto;
    };

    @DeleteMapping("{id}")
    public void apagaProduto(@PathVariable("id")  String id){
        produtoRepository.deleteById(id);
    };

    @PutMapping("{id}")
    public void atualizarProduto(@PathVariable("id") String id,
                                 @RequestBody Produto produto){
        produto.setId(id);
        produtoRepository.save(produto);
    };

    @GetMapping
    public List<Produto> buscarPorNome(@RequestParam("nome") String nome){
        return produtoRepository.findByNome(nome);
    };


}
