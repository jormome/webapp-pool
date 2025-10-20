package repositories;

import java.sql.SQLException;

import models.Usuario;

public interface UsuarioRepository extends Repository<Usuario>{
    Usuario porUsername(String username) throws SQLException;
}
