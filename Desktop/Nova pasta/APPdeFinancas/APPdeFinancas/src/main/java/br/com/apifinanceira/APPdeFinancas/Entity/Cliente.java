package br.com.apifinanceira.APPdeFinancas.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Cliente")
public class Cliente {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    @Column(nullable = false)
    private String nome;

    @Column(unique = true,nullable = false)
    private String cpf;

    @Column
    private  String email;


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
