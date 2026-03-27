package br.com.apifinanceira.APPdeFinancas.Repository;

import br.com.apifinanceira.APPdeFinancas.DTO.Request.ContaCorrenteRequestDTO;
import br.com.apifinanceira.APPdeFinancas.Entity.ContaCorrente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContaCorrenteRepository extends JpaRepository<ContaCorrente,Long> {

    boolean existsByagencia(ContaCorrenteRequestDTO contaCorrente);
}
