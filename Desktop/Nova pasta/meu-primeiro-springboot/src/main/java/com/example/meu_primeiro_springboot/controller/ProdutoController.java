package com.example.meu_primeiro_springboot.controller;

import com.example.meu_primeiro_springboot.Exception.RecursoNaoEncontrado;
import com.example.meu_primeiro_springboot.Service.ProdutoService;
import com.example.meu_primeiro_springboot.model.Produto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;
@RestController
@RequestMapping("api/produto")
public class ProdutoController {
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService){
        this.produtoService = produtoService;
    }
    @GetMapping
    public List<Produto> listarProdutos(){
       return produtoService.listarProdutos();
    }
    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizarProduto(
            @PathVariable Long id,
            @RequestBody Produto produto
    ) {
        Produto atualizado = produtoService.atualizar(id, produto);
        return ResponseEntity.ok(atualizado);
    }
@GetMapping("/{id}")
    public ResponseEntity<?> buscarProduto(@PathVariable Long id) {
    Produto produto = produtoService.BuscarPorId(id);
    return ResponseEntity.ok(produto);
}
@PostMapping
public Produto criarProduto(@RequestBody Produto produto){
        return produtoService.save(produto);
}
@DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id){
        produtoService.delete(id);
        return ResponseEntity.noContent().build();
}
}
