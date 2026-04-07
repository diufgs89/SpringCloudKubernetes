package org.springcloud.msvc.usuarios.msvc_usuarios.controllers;

import java.lang.StackWalker.Option;
import java.util.List;
import java.util.Optional;

import org.apache.coyote.Response;
import org.springcloud.msvc.usuarios.msvc_usuarios.models.entity.Usuario;
import org.springcloud.msvc.usuarios.msvc_usuarios.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/usuarios")
    public List<?> listar() {
        return usuarioService.listar();
    }

    @GetMapping("/usuarios/{id}")
    public  ResponseEntity<?> usuarioPorId(@PathVariable Long id) {
        //return usuarioService.porId(id).orElseThrow();
        Optional<Usuario> usuarioOptional = usuarioService.porId(id);
        if (usuarioOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(usuarioOptional.get());
    }
}
