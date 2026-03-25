package com.example.meu_primeiro_springboot.Exception;

public class RecursoNaoEncontrado extends  RuntimeException{

    public RecursoNaoEncontrado(String mensagem){
        super(mensagem);
    }
}
