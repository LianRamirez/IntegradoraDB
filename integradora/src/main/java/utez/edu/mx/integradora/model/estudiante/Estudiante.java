package utez.edu.mx.integradora.model.estudiante;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import utez.edu.mx.integradora.model.grupo.Grupo;
import utez.edu.mx.integradora.model.usuario.Usuario;

@Entity
@Table(name = "estudiantes")
@Getter
@Setter
@NoArgsConstructor
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull(message = "El usuario es obligatorio")
    @OneToOne
    @JoinColumn(name = "id_usuario", nullable = false, unique = true)
    private Usuario usuario;

    @NotNull(message = "El grupo es obligatorio")
    @ManyToOne
    @JoinColumn(name = "id_grupo", nullable = false)
    private Grupo grupo;

    @NotBlank(message = "La matricula es obligatoria")
    @Size(max = 20, message = "La matricula no puede pasar de 20 caracteres")
    @Column(length = 20, nullable = false, unique = true)
    private String matricula;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 50, message = "El nombre no puede pasar de 50 caracteres")
    @Column(length = 50, nullable = false)
    private String nombre;

    @NotBlank(message = "El apellido paterno es obligatorio")
    @Size(max = 50, message = "El apellido paterno no puede pasar de 50 caracteres")
    @Column(length = 50, nullable = false)
    private String apellidoPaterno;

    @Size(max = 50, message = "El apellido materno no puede pasar de 50 caracteres")
    @Column(length = 50)
    private String apellidoMaterno;

    @Size(max = 15, message = "El telefono no puede pasar de 15 caracteres")
    @Column(length = 15)
    private String telefono;

    @NotNull(message = "El estado es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoEstudiante estado;
}