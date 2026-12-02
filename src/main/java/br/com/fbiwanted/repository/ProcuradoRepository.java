package br.com.fbiwanted.repository;

import br.com.fbiwanted.model.Procurado;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProcuradoRepository extends MongoRepository<Procurado, String> {
}
