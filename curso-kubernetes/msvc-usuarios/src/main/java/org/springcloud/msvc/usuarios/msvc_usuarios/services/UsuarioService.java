package org.springcloud.msvc.usuarios.msvc_usuarios.services;

import java.util.List;
import java.util.Optional;

import org.springcloud.msvc.usuarios.msvc_usuarios.models.entity.Usuario;

public interface UsuarioService {
    List<Usuario> listar();
    Optional<Usuario> porId(Long id);
    Usuario guardar(Usuario usuario);
    void eliminar(Long id);
}
