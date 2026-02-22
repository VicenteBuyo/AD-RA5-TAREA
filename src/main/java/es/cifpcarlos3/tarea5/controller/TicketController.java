package es.cifpcarlos3.tarea5.controller;

import es.cifpcarlos3.tarea5.model.Comentario;
import es.cifpcarlos3.tarea5.model.Ticket;
import es.cifpcarlos3.tarea5.repository.TecnicoRepository;
import es.cifpcarlos3.tarea5.repository.TicketRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {
    private final TicketRepository ticketRepository;
    private final TecnicoRepository tecnicoRepository;

    public TicketController(TicketRepository ticketRepository, TecnicoRepository tecnicoRepository) {
        this.ticketRepository = ticketRepository;
        this.tecnicoRepository = tecnicoRepository;
    }

    // GET /Tickets -> Lista completa de tickets
    @GetMapping
    public ResponseEntity<List<Ticket>> listarTodos() {
        // Obtenemos toda la lista de tickets
        List<Ticket> tickets = ticketRepository.findAll();
        // OK: 200
        return ResponseEntity.ok(tickets);
    }

    // GET /Tickets/id -> Información de un ticket
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> buscarPorId(@PathVariable String id) {
        // Buscamos el ticket por Id
        Ticket ticket = ticketRepository.findById(id).orElse(null);

        // Si no existe...
        if (ticket == null) {
            // NOT FOUND: 404
            return ResponseEntity.notFound().build();
        }

        // OK: 200
        return  ResponseEntity.ok(ticket);
    }

    // POST /Tickets -> Crear un ticket
    @PostMapping
    public ResponseEntity<Ticket> registrarTicket(@Valid @RequestBody Ticket nuevoTicket) {
        // Si viene con TecncicoId, comprobamos si el TecnicoID es válido
        if (nuevoTicket.getTecnicoId() != null){
            if (nuevoTicket.getTecnicoId().getId() == null || // El String de ID no está vacío
                    !tecnicoRepository.existsById(nuevoTicket.getTecnicoId().getId())) { // y el técnico existe
                // Si no existe...
                // BAD REQUEST: 400
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        }

        // Registramos al ticket
        Ticket ticket = ticketRepository.save(nuevoTicket);

        // CREATED: 201
        return ResponseEntity.status(HttpStatus.CREATED).body(ticket);
    }

    // PUT /Tickets/id -> Modificar un ticket
    @PutMapping("/{id}")
    public ResponseEntity<Ticket> actualizarTicket(@PathVariable String id,@Valid @RequestBody Ticket datosNuevos) {

        //Buscamos el ticket por id
        Ticket ticketAntiguo = ticketRepository.findById(id).orElse(null);

        // Si el ticket no existe...
        if (ticketAntiguo == null) {
            // NOT FOUND: 404
            return ResponseEntity.notFound().build();
        }

        // Actualizamos los campos simples
        ticketAntiguo.setEstado(datosNuevos.getEstado());
        ticketAntiguo.setDescripcion(datosNuevos.getDescripcion());
        ticketAntiguo.setTitulo(datosNuevos.getTitulo());
        ticketAntiguo.setPrioridad(datosNuevos.getPrioridad());

        // Si no trae técnicoid...
        if (datosNuevos.getTecnicoId() != null) {
            // Obtenemos ID del técnico recibida
            String idTecnico = datosNuevos.getTecnicoId().getId();

            // Si la ID es null..
            if (idTecnico == null) {
                // BAD REQUEST: 404
                return  ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }


            // Si el técnico recibido no existe...
            if (!tecnicoRepository.existsById(idTecnico)) {
                // BAD REQUEST: 400
                return  ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }

            // Actualizamos el campo del técnico
            ticketAntiguo.setTecnicoId(datosNuevos.getTecnicoId());


        }
        // Guardamos el ticket
        ticketRepository.save(ticketAntiguo);

        // OK: 200
        return ResponseEntity.ok(ticketAntiguo);



    }

    // DELETE /tickets/id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTicket(@PathVariable String id) {
        // Buscamos el ticket por id
        Ticket ticket = ticketRepository.findById(id).orElse(null);

        // Si es null...
        if (ticket == null) {
            // NOT FOUND: 404
            return ResponseEntity.notFound().build();
        }

        // Si existe, lo borramos
        ticketRepository.delete(ticket);

        // NO CONTENT: 204
        return ResponseEntity.noContent().build();
    }

    //GET /tickets/tecnico/id -> Obtener tickets asignados a un técnico
    @GetMapping("/tecnicos/{id}")
    public ResponseEntity<List<Ticket>> listarTicketsDeTecnico(@PathVariable String id) {

        // Comprobamos que el técnico existe
        if (!tecnicoRepository.existsById(id)) {
            // NOT FOUND: 404
            return ResponseEntity.notFound().build();
        }

        // Obtenemos la lista de tickets del técncio
        List<Ticket> ticketsDeTecnico = ticketRepository.findByTecnicoId_Id(id);

        // OK: 200
        return  ResponseEntity.ok(ticketsDeTecnico);

    }

    // PUT /ticket/id -> Añadir comentario a ticket
    @PutMapping("/{id}/comentarios")
    public ResponseEntity<Ticket> anadirComentario(@PathVariable String id, @Valid @RequestBody Comentario comentario) {
        // Buscamos el ticket por Id
        Ticket ticket =  ticketRepository.findById(id).orElse(null);

        // Si el ticket no es encontrado...
        if (ticket == null) {
            // NOT FOUND: 404
            return ResponseEntity.notFound().build();
        }

        // Obtenemos la lista de comentarios del ticket
        List<Comentario> comentariosTicket =  ticket.getComentarios();

        comentario.setFecha(LocalDate.now());

        // Añadimos el comentario al final
        comentariosTicket.add(comentario);

        // Actualizamos la lista de comentarios
        ticket.setComentarios(comentariosTicket);

        // Actualizamos el ticket
        ticketRepository.save(ticket);

        // OK: 200
        return ResponseEntity.ok(ticket);

    }
}


