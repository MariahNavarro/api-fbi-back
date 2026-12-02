package br.com.fbiwanted.service;

import br.com.fbiwanted.model.Procurado;
import br.com.fbiwanted.repository.ProcuradoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProcuradoService {

    private final ProcuradoRepository repository;

    public ProcuradoService(ProcuradoRepository repository) {
        this.repository = repository;
    }

    public Procurado criar(Procurado procurado) {
        procurado.setId(null);
        return repository.save(procurado);
    }

    public List<Procurado> listarTodos() {
        return repository.findAll();
    }

    public Optional<Procurado> buscarPorId(String id) {
        return repository.findById(id);
    }

    public Optional<Procurado> atualizar(String id, Procurado dados) {
        return repository.findById(id).map(procuradoExistente -> {
            dados.setId(procuradoExistente.getId());
            return repository.save(dados);
        });
    }

    public boolean remover(String id) {
        return repository.findById(id)
                .map(procurado -> {
                    repository.delete(procurado);
                    return true;
                })
                .orElse(false);
    }
}
