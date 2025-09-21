package br.com.api.digitaldriver.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import br.com.api.digitaldriver.domain.Modelo;
import br.com.api.digitaldriver.service.ModeloService;

@RestController
@RequestMapping("/api/v1/modelos")
public class ModeloController {

    @Autowired
    private ModeloService service;

    @GetMapping
    public ResponseEntity<List<Modelo>> listarModelos() {
        return ResponseEntity.ok(service.listarModelos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Modelo> obterModelo(@PathVariable Long id) {
        Optional<Modelo> modelo = service.obterModeloId(id);
        return modelo.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Modelo> incluir(@RequestBody Modelo modelo) {
        Modelo novo = service.incluirModelo(modelo);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Modelo> atualizar(@PathVariable Long id, @RequestBody Modelo modelo) {
        Modelo atualizado = service.atualizarModelo(id, modelo);
        return (atualizado != null) ? ResponseEntity.ok(atualizado) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletado = service.deletarModelo(id);
        return deletado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
