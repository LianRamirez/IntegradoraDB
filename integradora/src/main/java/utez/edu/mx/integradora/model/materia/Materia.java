package utez.edu.mx.integradora.model.materia;

import utez.edu.mx.integradora.model.carrera.Carrera;
import utez.edu.mx.integradora.model.profesor.Profesor;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "materias")
@Getter
@Setter
@NoArgsConstructor
public class Materia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull(message = "La carrera es obligatoria")
    @ManyToOne
    @JoinColumn(name = "id_carrera", nullable = false)
    private Carrera carrera;

    @NotNull(message = "El profesor es obligatorio")
    @ManyToOne
    @JoinColumn(name = "id_profesor", nullable = false)
    private Profesor profesor;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede pasar de 100 caracteres")
    @Column(length = 100, nullable = false)
    private String nombre;

    @NotNull(message = "El cuatrimestre es obligatorio")
    @Min(value = 1, message = "El cuatrimestre debe ser mayor a 0")
    @Column(nullable = false)
    private Integer cuatrimestre;

    @Size(max = 20, message = "La clave no puede pasar de 20 caracteres")
    @Column(length = 20)
    private String clave;
}
