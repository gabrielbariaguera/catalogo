package br.com.fatec.catalogo.config;

import br.com.fatec.catalogo.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class UsuarioDataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioService usuarioService;

    @Override
    public void run(String... args) {
        usuarioService.criarOuAtualizarUsuarioPadrao("Administrador", "admin", "admin@catalogo.local", "admin123", "ADMIN");
        usuarioService.criarOuAtualizarUsuarioPadrao("Aluno", "aluno", "aluno@catalogo.local", "12345", "USER");
    }
}
