package br.com.apifinanceira.APPdeFinancas.Service;

import br.com.apifinanceira.APPdeFinancas.DTO.Request.ClienteRequestDTO;
import br.com.apifinanceira.APPdeFinancas.DTO.Response.ClienteResponseDTO;
import br.com.apifinanceira.APPdeFinancas.Repository.ClienteRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;

   public ClienteResponseDTO salvar(final ClienteRequestDTO clienteRequestDTO){

   }

   public void verificarcpfduplicado(final ClienteRequestDTO clienteRequestDTO){
       var numero = clienteRepository.existsByCpf(clienteRequestDTO);
   }
}
