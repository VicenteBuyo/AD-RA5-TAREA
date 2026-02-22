package es.cifpcarlos3.tarea5.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Comentario {
    private String autor;
    private String texto;
    private LocalDate fecha = LocalDate.now();
}
