package com.example.meu_primeiro_springboot.model;
import jakarta.persistence.*;
import org.hibernate.annotations.GeneratorType;

@Entity
@Table(name = "Usuarios")
public class Usuarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true,nullable = false)
    private String nome;

    @Column(nullable = false)
    private String password;

    public Usuarios(){

    }
    public Usuarios(String nome,String password){
        this.nome = nome;
        this.password = password;
    }
    public Long getId(){
        return id;
    }
    public String getNome(){
        return nome;
    }
    public String getPassword(){
        return password;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public void setPassword(String password){
        this.password = password;
    }
}
