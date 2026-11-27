package utez.edu.mx.integradora.DTO;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CalificacionRequest {
    @NotNull(message = "El id del profesor es obligatorio")
    private Long idProfesor;

    @NotNull(message = "El id del estudiante es obligatorio")
    private Long idEstudiante;

    @NotNull(message = "El id de la unidad es obligatorio")
    private Long idUnidad;

    @DecimalMin(value = "0.0", message = "La calificación mínima es 0.0")
    @DecimalMax(value = "10.0", message = "La calificación máxima es 10.0")
    @NotNull(message = "La calificación es obligatoria")
    private BigDecimal calificacion;
}