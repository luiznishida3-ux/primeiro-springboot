package com.example.meu_primeiro_springboot.controller;

import com.example.meu_primeiro_springboot.Service.MensagemService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class MensagemController {
private final MensagemService MensagemService;

public MensagemController(MensagemService mensagemService){
    this.MensagemService = mensagemService;
}
@GetMapping("/mensagem")
public String mensagem(){
   return MensagemService.obterMensagem();
}
}
