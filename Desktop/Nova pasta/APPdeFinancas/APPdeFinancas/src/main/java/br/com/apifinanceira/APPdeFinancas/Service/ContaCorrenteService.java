package br.com.apifinanceira.APPdeFinancas.Service;

import br.com.apifinanceira.APPdeFinancas.DTO.Request.ContaCorrenteRequestDTO;
import br.com.apifinanceira.APPdeFinancas.DTO.Response.ContaCorrenteResponseDTO;
import br.com.apifinanceira.APPdeFinancas.Entity.ContaCorrente;
import br.com.apifinanceira.APPdeFinancas.Repository.ContaCorrenteRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;

public class ContaCorrenteService {

    @Autowired
    private static ContaCorrenteRepository contaCorrenteRepository;



    public  ContaCorrenteResponseDTO salvar(final ContaCorrenteRequestDTO contaCorrenteRequestDTO){

        var contaCorrente = new ContaCorrente();


        BeanUtils.copyProperties(contaCorrenteRequestDTO,contaCorrente);

         contaCorrenteRepository.save(contaCorrente);

        return new ContaCorrenteResponseDTO(
                contaCorrente.getCliente(),
                contaCorrente.getAgencia(),
                contaCorrente.getSaldo()
        );
    }
}
