package br.com.fbiwanted.controller;

import br.com.fbiwanted.model.Procurado;
import br.com.fbiwanted.service.ProcuradoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/procurados")
public class ProcuradoController {

    private final ProcuradoService service;

    public ProcuradoController(ProcuradoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Procurado> criar(@Valid @RequestBody Procurado procurado) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(procurado));
    }

    @GetMapping
    public ResponseEntity<List<Procurado>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Procurado> buscarPorId(@PathVariable String id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Procurado> atualizar(
            @PathVariable String id,
            @Valid @RequestBody Procurado procurado
    ) {
        return service.atualizar(id, procurado)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable String id) {
        if (!service.remover(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
