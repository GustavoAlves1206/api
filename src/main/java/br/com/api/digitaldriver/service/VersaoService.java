package br.com.api.digitaldriver.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.api.digitaldriver.domain.Versao;
import br.com.api.digitaldriver.domain.Modelo;
import br.com.api.digitaldriver.repository.VersaoRepository;
import br.com.api.digitaldriver.repository.ModeloRepository;

@Service
public class VersaoService {

    @Autowired
    private VersaoRepository versaoRepository;

    @Autowired
    private ModeloRepository modeloRepository;

    public List<Versao> listarVersoes() {
        return versaoRepository.findAll();
    }

    public Optional<Versao> obterVersaoId(Long id) {
        return versaoRepository.findById(id);
    }

    public Versao incluirVersao(Versao versao) {
        if (versao.getModelo() == null || versao.getModelo().getId() == null) {
            throw new IllegalArgumentException("Modelo inválido: não informado");
        }

        Modelo modelo = modeloRepository.findById(versao.getModelo().getId())
            .orElseThrow(() -> new IllegalArgumentException("Modelo não encontrado com ID: " + versao.getModelo().getId()));

        versao.setModelo(modelo);
        return versaoRepository.save(versao);
    }

    public Versao atualizarVersao(Long id, Versao novaVersao) {
        return versaoRepository.findById(id).map(versao -> {
            versao.setNome(novaVersao.getNome());

            if (novaVersao.getModelo() == null || novaVersao.getModelo().getId() == null) {
                throw new IllegalArgumentException("Modelo inválido: não informado");
            }

            Modelo modelo = modeloRepository.findById(novaVersao.getModelo().getId())
                .orElseThrow(() -> new IllegalArgumentException("Modelo não encontrado com ID: " + novaVersao.getModelo().getId()));

            versao.setModelo(modelo);

            return versaoRepository.save(versao);
        }).orElse(null);
    }

    public boolean deletarVersao(Long id) {
        if (versaoRepository.existsById(id)) {
            versaoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}