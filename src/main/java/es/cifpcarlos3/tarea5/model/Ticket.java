package es.cifpcarlos3.tarea5.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data

@Document(collection = "tickets")
public class Ticket {
    @Id
    private String id;
    @NotBlank(message = "El título es obligatorio")
    private String titulo;
    private String descripcion;
    private String prioridad;
    private String estado;
    @CreatedDate
    private LocalDate fechaCreacion;
    // Referencia a otro modelo, por lo que usamos DBRef,
    @DBRef
    private Tecnico tecnicoId;
    private List<Comentario> comentarios =  new ArrayList<>();
}
