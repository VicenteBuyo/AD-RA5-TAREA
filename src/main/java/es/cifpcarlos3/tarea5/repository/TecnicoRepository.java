package es.cifpcarlos3.tarea5.repository;

import es.cifpcarlos3.tarea5.model.Tecnico;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TecnicoRepository extends MongoRepository<Tecnico, String> {
}
