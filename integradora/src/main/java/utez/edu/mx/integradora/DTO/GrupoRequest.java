package utez.edu.mx.integradora.DTO;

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
public class GrupoRequest {
    @NotNull(message = "El id de la generación es obligatorio")
    private Long idGeneracion;

    @NotBlank(message = "La letra del grupo es obligatoria")
    private String letra;
}