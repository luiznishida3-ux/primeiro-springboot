package com.example.meu_primeiro_springboot.repository;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Repository
public class MensagemRepository {

public static String obterMensagem(){
    return "Olá do Java";
}

}