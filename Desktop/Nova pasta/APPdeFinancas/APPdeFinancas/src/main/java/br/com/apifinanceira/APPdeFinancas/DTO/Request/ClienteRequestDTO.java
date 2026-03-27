package br.com.apifinanceira.APPdeFinancas.DTO.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CPF;

public record ClienteRequestDTO(

        @NotBlank(message = "O campo nome é obrigatorio")
        @Size(message = "O campo nome teve ter pelo menos",min = 3)
        String nome,

        @NotBlank(message = "O campo CPF é invalido")
        @CPF(message = "O campo CPF precisa ser valido")
        String cpf,

        @NotBlank(message = "O campo email é obrigatorio")
        @Email(message = "O campo email precisa ser valido")
        String email
) {
}
