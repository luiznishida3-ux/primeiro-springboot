package br.com.apifinanceira.APPdeFinancas.Repository;

import br.com.apifinanceira.APPdeFinancas.Entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente,Long> {
   boolean existsByCpf(Cliente cliente);
}
