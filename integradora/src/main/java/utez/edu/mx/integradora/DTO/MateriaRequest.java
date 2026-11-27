package utez.edu.mx.integradora.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MateriaRequest {
    @NotNull(message = "El id de la carrera es obligatorio")
    private Long idCarrera;

    @NotNull(message = "El id del profesor es obligatorio")
    private Long idProfesor;

    @NotBlank(message = "El nombre de la materia es obligatorio")
    private String nombre;

    @Min(value = 1, message = "El cuatrimestre debe ser mayor a 0")
    @NotNull(message = "El cuatrimestre es obligatorio")
    private Integer cuatrimestre;

    private String clave;

    @Min(value = 1, message = "Debe tener al menos 1 unidad")
    @NotNull(message = "La cantidad de unidades es obligatoria")
    private Integer cantidadUnidades;
}