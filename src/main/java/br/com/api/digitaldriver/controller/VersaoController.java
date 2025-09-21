package br.com.api.digitaldriver.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import br.com.api.digitaldriver.domain.Versao;
import br.com.api.digitaldriver.service.VersaoService;

@RestController
@RequestMapping("/api/v1/versoes")
public class VersaoController {

    @Autowired
    private VersaoService service;

    @GetMapping
    public ResponseEntity<List<Versao>> listarVersoes() {
        return ResponseEntity.ok(service.listarVersoes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Versao> obterVersao(@PathVariable Long id) {
        Optional<Versao> versao = service.obterVersaoId(id);
        return versao.map(ResponseEntity::ok)
                     .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> incluir(@RequestBody Versao versao) {
        try {
            Versao nova = service.incluirVersao(versao);
            return ResponseEntity.status(HttpStatus.CREATED).body(nova);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody Versao versao) {
        try {
            Versao atualizada = service.atualizarVersao(id, versao);
            if (atualizada == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(atualizada);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletado = service.deletarVersao(id);
        return deletado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}