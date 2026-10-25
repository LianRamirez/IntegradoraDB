package utez.edu.mx.integradora.model.calificacion;

import utez.edu.mx.integradora.model.estudiante.Estudiante;
import utez.edu.mx.integradora.model.grupo.Grupo;
import utez.edu.mx.integradora.model.materia.Unidad;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "calificaciones")
@Getter 
@Setter
@NoArgsConstructor
public class Calificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull(message = "El estudiante es obligatorio")
    @ManyToOne
    @JoinColumn(name = "id_estudiante", nullable = false)
    private Estudiante estudiante;

    @NotNull(message = "La unidad es obligatoria")
    @ManyToOne
    @JoinColumn(name = "id_unidad", nullable = false)
    private Unidad unidad;

    @NotNull(message = "El grupo es obligatorio")
    @ManyToOne
    @JoinColumn(name = "id_grupo", nullable = false)
    private Grupo grupo;

    @NotNull(message = "El cuatrimestre cursado es obligatorio")
    @Min(value = 1, message = "El cuatrimestre cursado debe ser mayor a 0")
    @Column(nullable = false)
    private Integer cuatrimestreCursado;

    @DecimalMin(value = "0.0", message = "La calificacion minima es 0")
    @DecimalMax(value = "10.0", message = "La calificacion maxima es 10")
    @Column(precision = 4, scale = 2)
    private BigDecimal calificacion;

    @Column (nullable = false)
    private LocalDateTime fechaCaptura;
}
