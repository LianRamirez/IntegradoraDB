package utez.edu.mx.integradora.model.grupo;

import utez.edu.mx.integradora.model.carrera.Generacion;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "grupos")
@Getter
@Setter
@NoArgsConstructor
public class Grupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull(message = "La generacion es obligatoria")
    @ManyToOne
    @JoinColumn(name = "id_generacion", nullable = false)
    private Generacion generacion;

    @NotBlank(message = "La letra es obligatoria")
    @Size(max = 5, message = "La letra no puede pasar de 5 caracteres")
    @Column(length = 5, nullable = false)
    private String letra;

    @NotNull(message = "El cuatrimestre actual es obligatorio")
    @Min(value = 1, message = "El cuatrimestre actual debe ser mayor a 0")
    @Column(nullable = false)
    private Integer cuatrimestreActual = 1;
    
    @Enumerated(EnumType.STRING)
    private EstatusGrupo estatus;
}
