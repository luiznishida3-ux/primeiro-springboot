package com.example.meu_primeiro_springboot.Service;

import com.example.meu_primeiro_springboot.Exception.RecursoNaoEncontrado;
import com.example.meu_primeiro_springboot.model.Produto;
import com.example.meu_primeiro_springboot.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }
    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }
    public Produto atualizar(Long id, Produto novoProduto) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontrado("Produto com ID " + id + " não encontrado"));

        produto.setNome(novoProduto.getNome());
        produto.setPreco(novoProduto.getpreco());

        return produtoRepository.save(produto);
    }

    public Produto BuscarPorId(long id){
        Produto produto = produtoRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontrado(("Produto com o " + id + " não encontrado")));
        return produto;
    }
    public Produto save(Produto produto){
        return produtoRepository.save(produto);
    }
    public void delete(Long id) {
        if (!produtoRepository.existsById(id)) {
            throw new RecursoNaoEncontrado("Produto com ID" + id + "não encontrado");
        } else {
            produtoRepository.deleteById(id);
        }
    }
}
