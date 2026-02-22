package es.cifpcarlos3.tarea5.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@AllArgsConstructor
@NoArgsConstructor
@Data

@Document(collection = "tecnicos")
public class Tecnico {
    @Id
    private String id;
    private String nombre;
    private String email;
    private String especialidad;
    private Boolean activo = true;
}
