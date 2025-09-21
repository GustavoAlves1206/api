package br.com.api.digitaldriver.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.api.digitaldriver.domain.Marca;
import br.com.api.digitaldriver.repository.MarcaRepository;

@Service
public class MarcaService {

    @Autowired
    private MarcaRepository repository;

    public List<Marca> listarMarcas() {
        return repository.findAll();
    }

    public Optional<Marca> obterMarcaId(Long id) {
        return repository.findById(id);
    }

    public Marca incluirMarca(Marca marca) {
        return repository.save(marca);
    }

    public Marca atualizarMarca(Long id, Marca novaMarca) {
        return repository.findById(id).map(marca -> {
            marca.setNome(novaMarca.getNome());
            return repository.save(marca);
        }).orElse(null);
    }

    public boolean deletarMarca(Long id) {
        Optional<Marca> marca = repository.findById(id);
        if (marca.isPresent()) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}