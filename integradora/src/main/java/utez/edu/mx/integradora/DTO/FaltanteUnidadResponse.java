package utez.edu.mx.integradora.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FaltanteUnidadResponse {
    private Long idMateria;
    private String materia;
    private String profesor;
    private Long idUnidad;
    private Integer numeroUnidad;
    private String nombreUnidad;
    private long alumnosPendientes;
    private long totalAlumnosActivos;
}