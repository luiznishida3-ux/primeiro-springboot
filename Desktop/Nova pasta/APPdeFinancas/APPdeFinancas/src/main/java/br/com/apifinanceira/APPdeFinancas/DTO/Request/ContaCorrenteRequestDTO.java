package br.com.apifinanceira.APPdeFinancas.DTO.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ContaCorrenteRequestDTO(

        @NotBlank
        @Size(message = "O campo nome deve ter pelo menos 3 caracteres", min = 3)
        String nome,

        @NotBlank(message = "O campo agencia é obrigatorio")
        int agencia
) {
}
