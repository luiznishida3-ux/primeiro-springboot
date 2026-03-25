package com.example.meu_primeiro_springboot.Service;

import com.example.meu_primeiro_springboot.repository.MensagemRepository;
import org.springframework.stereotype.Service;

@Service
public class MensagemService {
public final MensagemRepository mensagemRepository;

public MensagemService(MensagemRepository MensagemRepository){
this.mensagemRepository = MensagemRepository;
}
public String obterMensagem(){
    return mensagemRepository.obterMensagem();
}
}
