package br.com.api.digitaldriver.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.api.digitaldriver.domain.Modelo;
import br.com.api.digitaldriver.repository.ModeloRepository;

@Service
public class ModeloService {

    @Autowired
    private ModeloRepository repository;

    public List<Modelo> listarModelos() {
        return repository.findAll();
    }

    public Optional<Modelo> obterModeloId(Long id) {
        return repository.findById(id);
    }

    public Modelo incluirModelo(Modelo modelo) {
        return repository.save(modelo);
    }

    public Modelo atualizarModelo(Long id, Modelo novoModelo) {
        return repository.findById(id).map(modelo -> {
            modelo.setNome(novoModelo.getNome());
            modelo.setMarca(novoModelo.getMarca());
            return repository.save(modelo);
        }).orElse(null);
    }

    public boolean deletarModelo(Long id) {
        Optional<Modelo> modelo = repository.findById(id);
        if (modelo.isPresent()) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
