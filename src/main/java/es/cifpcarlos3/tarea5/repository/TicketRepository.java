package es.cifpcarlos3.tarea5.repository;

import es.cifpcarlos3.tarea5.model.Ticket;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TicketRepository extends MongoRepository<Ticket, String> {
    boolean existsByTecnicoId_Id(String tecnicoId);
    List<Ticket> findByTecnicoId_Id(String tecnicoId);
}
