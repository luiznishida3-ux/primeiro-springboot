package br.com.apifinanceira.APPdeFinancas.Controller;

import br.com.apifinanceira.APPdeFinancas.DTO.Request.ContaCorrenteRequestDTO;
import br.com.apifinanceira.APPdeFinancas.DTO.Response.ContaCorrenteResponseDTO;
import br.com.apifinanceira.APPdeFinancas.Entity.ContaCorrente;
import br.com.apifinanceira.APPdeFinancas.Repository.ContaCorrenteRepository;
import br.com.apifinanceira.APPdeFinancas.Service.ContaCorrenteService;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/conta")
public class ContaCorrenteController {

    @Autowired
    private ContaCorrenteService contaCorrenteService;

    private ContaCorrenteRepository contaCorrenteRepository;

    @PostMapping
    public ResponseEntity<ContaCorrenteResponseDTO> salvar(@Valid @RequestBody ContaCorrenteRequestDTO contaCorrenteRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(contaCorrenteService.salvar(contaCorrenteRequestDTO));
    }
    @PutMapping("{Id}")
    public ResponseEntity<ContaCorrenteResponseDTO> saque(@PathVariable(value = "Id") Long Id, @RequestBody ContaCorrenteRequestDTO contaCorrenteRequestDTO){
 var clienteOptional = contaCorrenteRepository.findById(Id);

    }
}
