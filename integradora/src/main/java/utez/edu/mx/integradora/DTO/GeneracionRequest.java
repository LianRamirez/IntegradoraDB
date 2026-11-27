package utez.edu.mx.integradora.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GeneracionRequest {
    @NotNull(message = "El id de la carrera es obligatorio")
    private Long idCarrera;

    @NotBlank(message = "El nombre de la generación es obligatorio")
    private String nombre;

    private LocalDate fechaInicio;
}