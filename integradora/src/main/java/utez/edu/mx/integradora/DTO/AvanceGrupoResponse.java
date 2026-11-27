package utez.edu.mx.integradora.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AvanceGrupoResponse {
    private Long idGrupo;
    private String carrera;
    private String generacion;
    private String letra;
    private Integer cuatrimestreActual;
    private String estatus;
    private boolean calificacionesCompletas;
    private long calificacionesCapturadas;
    private long calificacionesTotalesRequeridas;
    private List<String> materiasDelPeriodo;
    private List<FaltanteUnidadResponse> materiasUnidadesFaltantes;
}