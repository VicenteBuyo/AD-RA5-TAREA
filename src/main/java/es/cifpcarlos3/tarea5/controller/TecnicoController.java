package es.cifpcarlos3.tarea5.controller;

import es.cifpcarlos3.tarea5.model.Tecnico;
import es.cifpcarlos3.tarea5.repository.TecnicoRepository;
import es.cifpcarlos3.tarea5.repository.TicketRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tecnicos")
public class TecnicoController {

    private final TecnicoRepository tecnicoRepository;
    private final TicketRepository ticketRepository;

    public TecnicoController(TecnicoRepository tecnicoRepository, TicketRepository ticketRepository) {
        this.tecnicoRepository = tecnicoRepository;
        this.ticketRepository = ticketRepository;
    }

    // GET /Tecnicos -> Lista completa de técnicos
    @GetMapping
    public ResponseEntity<List<Tecnico>> listarTodos(){
        // Obtenemos toda la lista de técnicos
        List<Tecnico> tecnicos = tecnicoRepository.findAll();
        return ResponseEntity.ok(tecnicos); // OK: 200
    }

    // GET /Tecnicos/id -> Información de un técnico
    @GetMapping("/{id}")
    public ResponseEntity<Tecnico> buscarPorId(@PathVariable String id){
        // Buscamos el técncio por ID
        Tecnico tecnico = tecnicoRepository.findById(id).orElse(null);

        // Si es null...
        if (tecnico == null){
            // NOT FOUND: 404
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(tecnico); // OK: 200
    }

    // POST /Tecnicos -> Registrar un nuevo técnico
    @PostMapping
    public ResponseEntity<Tecnico> registrarTecnico(@Valid @RequestBody Tecnico nuevotecnico){
        // Registramos el técnico
        Tecnico tecnico =  tecnicoRepository.save(nuevotecnico);
        // CREATED: 201
        return ResponseEntity.status(HttpStatus.CREATED).body(tecnico);
    }

    // PUT /Tecnicos/id -> Modificar un técnico
    @PutMapping("/{id}")
    public ResponseEntity<Tecnico> modificarTecnico( @PathVariable String id, @RequestBody Tecnico datosnuevos){
        // Buscamos al técnico por id
        Tecnico tecnicoAntiguo = tecnicoRepository.findById(id).orElse(null);

        // Si existe el técnico...
        if (tecnicoAntiguo != null){
            // Actualizamos los datos
            tecnicoAntiguo.setNombre(datosnuevos.getNombre());
            tecnicoAntiguo.setEmail(datosnuevos.getEmail());
            tecnicoAntiguo.setEspecialidad(datosnuevos.getEspecialidad());
            tecnicoAntiguo.setActivo(datosnuevos.getActivo());

            // Guardamos el técnico
            tecnicoRepository.save(tecnicoAntiguo);

            // OK: 200
            return ResponseEntity.ok(tecnicoAntiguo);
        }

        // Si no existe el técnico...
        // NOT FOUND: 404
        return ResponseEntity.notFound().build();
    }

    // DELETE /Tecncicos/id -> Dar de baja un técncio (si no tiene tickets asignados)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTecnico(@PathVariable String id){
        // Buscamos al técnico por id
        Tecnico tecnico = tecnicoRepository.findById(id).orElse(null);
        // Si no existe...
        if (tecnico == null){
            // NOT FOUND: 404
            return ResponseEntity.notFound().build();
        }

        // Si tiene algún ticket asociado...
        if (ticketRepository.existsByTecnicoId_Id(id)){

            // CONFLICT: 409
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        // Borramos el técnico
        tecnicoRepository.delete(tecnico);

        // NO CONTENT: 204
        return ResponseEntity.noContent().build();
    }


}
