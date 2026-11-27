package utez.edu.mx.integradora.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UnidadRequest {
    @NotNull(message = "El id de la materia es obligatorio")
    private Long idMateria;

    @Min(value = 1, message = "El número de unidad debe ser mayor a 0")
    @NotNull(message = "El número de unidad es obligatorio")
    private Integer numeroUnidad;

    private String nombre;
}