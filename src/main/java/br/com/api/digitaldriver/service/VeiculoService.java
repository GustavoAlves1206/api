package br.com.api.digitaldriver.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import br.com.api.digitaldriver.domain.Veiculo;
import br.com.api.digitaldriver.repository.VeiculoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class VeiculoService {

    @Autowired
    private VeiculoRepository repository;

    public List<Veiculo> listarVeiculos() {
        return repository.findAll();
    }

    public Optional<Veiculo> obterPorId(Long id) {
        return repository.findById(id);
    }

    public Veiculo incluirVeiculo(Veiculo veiculo) {
        return repository.save(veiculo);
    }

    public Veiculo atualizarVeiculo(Long id, Veiculo novoVeiculo) {
        return repository.findById(id).map(veiculo -> {
            veiculo.setPlaca(novoVeiculo.getPlaca());
            veiculo.setAno(novoVeiculo.getAno());
            veiculo.setCor(novoVeiculo.getCor());
            veiculo.setQuilometragem(novoVeiculo.getQuilometragem());
            veiculo.setObservacoes(novoVeiculo.getObservacoes());
            veiculo.setUsuario(novoVeiculo.getUsuario());
            veiculo.setMarca(novoVeiculo.getMarca());
            veiculo.setPreco(novoVeiculo.getPreco());
            veiculo.setDataCadastro(novoVeiculo.getDataCadastro());
            return repository.save(veiculo);
        }).orElse(null);
    }

    public boolean deletarVeiculo(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}