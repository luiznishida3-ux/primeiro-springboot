package br.com.apifinanceira.APPdeFinancas.Controller;

import br.com.apifinanceira.APPdeFinancas.DTO.Request.ClienteRequestDTO;
import br.com.apifinanceira.APPdeFinancas.DTO.Response.ClienteResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v2/clientes")
public class ClienteController {


    @PostMapping
    public ResponseEntity<ClienteResponseDTO> salvar(@Valid, @RequestBody ClienteRequestDTO clienteRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.)
    }
}
