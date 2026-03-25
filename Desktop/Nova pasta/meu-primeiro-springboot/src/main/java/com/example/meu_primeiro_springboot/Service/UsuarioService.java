package com.example.meu_primeiro_springboot.Service;

import com.example.meu_primeiro_springboot.model.Usuarios;
import com.example.meu_primeiro_springboot.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.meu_primeiro_springboot.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }
    public Usuarios registrarUsuario(String nome,String password) {
        String senhaCriptografada = passwordEncoder.encode(password);
        Usuarios usuario = new Usuarios(nome, senhaCriptografada);
        return usuarioRepository.save(usuario);
    }
    public Optional<Usuarios> buscarporNome(String nome){
        return usuarioRepository.findByNome(nome);
    }
    public boolean matchesPassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }

}
