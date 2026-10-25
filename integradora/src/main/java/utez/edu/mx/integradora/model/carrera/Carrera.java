package utez.edu.mx.integradora.model.carrera;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "carreras")
@Getter
@Setter 
@NoArgsConstructor
public class Carrera {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede pasar de 100 caracteres")
    @Column(length = 100, nullable = false)
    private String nombre;

    @NotNull(message = "La duracion es obligatoria")
    @Min(value = 1, message = "La duracion debe ser de al menos 1 cuatrimestre")
    @Column(nullable = false)
    private Integer duracionCuatrimestres;

    @NotBlank(message = "La clave es obligatoria")
    @Size(max = 20, message = "La clave no puede pasar de 20 caracteres")
    @Column(length = 20, nullable = false, unique = true)
    private String clave;
}
