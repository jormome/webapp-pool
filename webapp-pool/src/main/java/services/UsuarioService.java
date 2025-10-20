package services;

import java.util.Optional;

import models.Usuario;

public interface UsuarioService {
    Optional<Usuario> login(String username, String password);
}
