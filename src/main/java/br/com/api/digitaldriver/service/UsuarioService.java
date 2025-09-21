package br.com.api.digitaldriver.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.api.digitaldriver.domain.Usuario;
import br.com.api.digitaldriver.repository.UsuarioRepository;
import br.com.api.digitaldriver.repository.VeiculoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private VeiculoRepository veiculoRepository;

    public List<Usuario> listarUsuarios() {
        return repository.findAll();
    }

    public Optional<Usuario> obterPorId(Long id) {
        return repository.findById(id);
    }

    public Usuario incluirUsuario(Usuario usuario) {
        return repository.save(usuario);
    }

    public Usuario atualizarUsuario(Long id, Usuario novoUsuario) {
        return repository.findById(id).map(usuario -> {
            usuario.setNome(novoUsuario.getNome());
            usuario.setEmail(novoUsuario.getEmail());
            usuario.setSenha(novoUsuario.getSenha());
            usuario.setTipo(novoUsuario.getTipo());
            return repository.save(usuario);
        }).orElse(null);
    }

    @Transactional
    public boolean deletarUsuario(Long id) {
        if (repository.existsById(id)) {
            // Apaga os veículos relacionados antes de apagar o usuário
            veiculoRepository.deleteByUsuarioId(id);

            // Apaga o usuário
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}