package com.campovet.service;

import com.campovet.dto.LoginRequest;
import com.campovet.dto.UsuarioRequest;
import com.campovet.entity.Usuario;
import com.campovet.exception.CredencialesInvalidasException;
import com.campovet.exception.RecursoNoEncontradoException;
import com.campovet.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Lógica de negocio de Usuarios: registro, roles e inicio de sesión (RF17). */
@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final RolService rolService;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repository, RolService rolService, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.rolService = rolService;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Usuario> listar() {
        return repository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado con id " + id));
    }

    @Transactional
    public Usuario crear(UsuarioRequest datos) {
        if (repository.existsByNombreIgnoreCase(datos.nombre())) {
            throw new IllegalArgumentException("Ya existe un usuario con ese nombre");
        }
        Usuario usuario = new Usuario();
        copiarDatos(usuario, datos);
        return repository.save(usuario);
    }

    @Transactional
    public Usuario actualizar(Long id, UsuarioRequest datos) {
        Usuario usuario = buscarPorId(id);
        copiarDatos(usuario, datos);
        return repository.save(usuario);
    }

    @Transactional
    public void eliminar(Long id) {
        repository.delete(buscarPorId(id));
        repository.flush();
    }

    /** Valida usuario y contraseña (compara contra el hash BCrypt). */
    public Usuario iniciarSesion(LoginRequest login) {
        Usuario usuario = repository.findByNombre(login.nombre())
                .orElseThrow(() -> new CredencialesInvalidasException("Usuario o contraseña incorrectos"));
        if (!passwordEncoder.matches(login.contrasena(), usuario.getContrasena())) {
            throw new CredencialesInvalidasException("Usuario o contraseña incorrectos");
        }
        return usuario;
    }

    private void copiarDatos(Usuario usuario, UsuarioRequest datos) {
        usuario.setNombre(datos.nombre());
        usuario.setContrasena(passwordEncoder.encode(datos.contrasena()));
        usuario.setRol(rolService.buscarPorId(datos.rolId()));
    }
}
