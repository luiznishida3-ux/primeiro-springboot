package br.com.apifinanceira.APPdeFinancas.DTO.Response;

public record ClienteResponseDTO(
        String nome,
        String cpf,
        String email
) {
}
