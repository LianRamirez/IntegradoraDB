package utez.edu.mx.integradora.model.profesor;

import utez.edu.mx.integradora.model.usuario.Usuario;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "profesores")
@Getter
@Setter
@NoArgsConstructor
public class Profesor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull(message = "El usuario es obligatorio")
    @OneToOne
    @JoinColumn(name = "id_usuario", nullable = false, unique = true)
    private Usuario usuario;

    @NotBlank(message = "El numero de empleado es obligatorio")
    @Size(max = 20, message = "El numero de empleado no puede pasar de 20 caracteres")
    @Column(length = 20, nullable = false, unique = true)
    private String numeroEmpleado;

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
}
