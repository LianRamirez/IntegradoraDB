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
public class CarreraRequest {
    @NotBlank(message = "El nombre de la carrera es obligatorio")
    private String nombre;

    @Min(value = 1, message = "La duración debe ser de al menos 1 cuatrimestre")
    @NotNull(message = "La duración es obligatoria")
    private Integer duracionCuatrimestres;

    @NotBlank(message = "La clave es obligatoria")
    private String clave;
}