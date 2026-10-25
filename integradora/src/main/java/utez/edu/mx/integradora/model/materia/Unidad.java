package utez.edu.mx.integradora.model.materia;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "unidades")
@Getter
@Setter
@NoArgsConstructor
public class Unidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull(message = "La materia es obligatoria")
    @ManyToOne
    @JoinColumn(name = "id_materia", nullable = false)
    private Materia materia;

    @NotNull(message = "El numero de unidad es obligatorio")
    @Min(value = 1, message = "El numero de unidad debe ser mayor a 0")
    @Column(nullable = false)
    private Integer numeroUnidad;

    @Size(max = 100, message = "El nombre no puede pasar de 100 caracteres")
    @Column(length = 100)
    private String nombre;
}
