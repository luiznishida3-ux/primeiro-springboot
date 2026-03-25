package com.example.meu_primeiro_springboot.controller;

import com.example.meu_primeiro_springboot.Security.JwtUtil;
import com.example.meu_primeiro_springboot.Service.UsuarioService;
import com.example.meu_primeiro_springboot.model.Usuarios;
import com.example.meu_primeiro_springboot.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioService usuarioService;
    public AuthController(UsuarioRepository usuarioRepository,UsuarioService usuarioService){
     this.usuarioRepository = usuarioRepository;
     this.usuarioService = usuarioService;
    }

    @GetMapping("/usuarios")
    public List<Usuarios> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String,String> request){
  Usuarios usuario = usuarioService.registrarUsuario(request.get("nome"),request.get("password"));
  return ResponseEntity.ok(usuario);
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> request){
        Optional<Usuarios> usuario = usuarioService.buscarporNome(request.get("nome"));
        if(usuario.isPresent() && usuarioService.matchesPassword(request.get("password"),usuario.get().getPassword())){
        String token = JwtUtil.generatedToken(usuario.get().getNome());
        return ResponseEntity.ok(Map.of("token",token));
    }
        return ResponseEntity.status(401).body("credenciais invalidas");
    }
}