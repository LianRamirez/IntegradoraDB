package utez.edu.mx.integradora.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utez.edu.mx.integradora.DTO.*;
import utez.edu.mx.integradora.model.carrera.Carrera;
import utez.edu.mx.integradora.model.carrera.Generacion;
import utez.edu.mx.integradora.model.estudiante.EstadoEstudiante;
import utez.edu.mx.integradora.model.estudiante.Estudiante;
import utez.edu.mx.integradora.model.grupo.Grupo;
import utez.edu.mx.integradora.model.materia.Materia;
import utez.edu.mx.integradora.model.materia.Unidad;
import utez.edu.mx.integradora.model.profesor.Profesor;
import utez.edu.mx.integradora.model.usuario.Usuario;
import utez.edu.mx.integradora.service.AcademicoService;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AcademicoService academicoService;

    public AdminController(AcademicoService academicoService) {
        this.academicoService = academicoService;
    }

    // HU-ADM-01: Usuarios 
    @PostMapping("/login")
    public ResponseEntity<Usuario> login(@Valid @RequestBody LoginRequest req) {
        return ResponseEntity.ok(academicoService.iniciarSesion(req));
    }

    @GetMapping("/usuarios")
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        return ResponseEntity.ok(academicoService.listarUsuarios());
    }

    @PostMapping("/usuarios")
    public ResponseEntity<Usuario> registrarUsuario(@Valid @RequestBody UsuarioRequest req) {
        return ResponseEntity.ok(academicoService.registrarUsuario(req));
    }

    @PutMapping("/usuarios/{id}")
    public ResponseEntity<Usuario> actualizarUsuario(@PathVariable Long id, @Valid @RequestBody UsuarioUpdateRequest req) {
        return ResponseEntity.ok(academicoService.actualizarUsuario(id, req));
    }

    @PatchMapping("/usuarios/{id}/estado")
    public ResponseEntity<Usuario> cambiarEstado(@PathVariable Long id, @RequestParam Boolean activo) {
        return ResponseEntity.ok(academicoService.cambiarEstadoUsuario(id, activo));
    }

    //  Profesores 
    @PostMapping("/profesores")
    public ResponseEntity<Profesor> registrarProfesor(@Valid @RequestBody ProfesorRequest req) {
        return ResponseEntity.ok(academicoService.registrarProfesor(req));
    }

    // HU-ADM-02: Estudiantes 
    @PostMapping("/estudiantes")
    public ResponseEntity<Estudiante> registrarEstudiante(@Valid @RequestBody EstudianteRequest req) {
        return ResponseEntity.ok(academicoService.registrarEstudiante(req));
    }

    @GetMapping("/estudiantes")
    public ResponseEntity<List<Estudiante>> listarEstudiantes(
            @RequestParam(required = false) EstadoEstudiante estado) {
        return ResponseEntity.ok(academicoService.listarEstudiantes(estado));
    }

    @GetMapping("/estudiantes/{id}")
    public ResponseEntity<Estudiante> consultarEstudiantePorId(@PathVariable Long id) {
        return ResponseEntity.ok(academicoService.consultarEstudiante(id));
    }

    @GetMapping("/estudiantes/matricula/{matricula}")
    public ResponseEntity<Estudiante> consultarEstudiantePorMatricula(@PathVariable String matricula) {
        return ResponseEntity.ok(academicoService.buscarEstudiantePorMatricula(matricula));
    }

    @PatchMapping("/estudiantes/{id}/estado")
    public ResponseEntity<Estudiante> cambiarEstadoEstudiante(
            @PathVariable Long id,
            @RequestParam EstadoEstudiante estado) {
        return ResponseEntity.ok(academicoService.cambiarEstadoEstudiante(id, estado));
    }

    // HU-ADM-03: Carreras, materias y plan 
    @PostMapping("/carreras")
    public ResponseEntity<Carrera> crearCarrera(@Valid @RequestBody CarreraRequest req) {
        return ResponseEntity.ok(academicoService.crearCarrera(req));
    }

    @PostMapping("/materias")
    public ResponseEntity<Materia> crearMateria(@Valid @RequestBody MateriaRequest req) {
        return ResponseEntity.ok(academicoService.crearMateria(req));
    }

    @PostMapping("/unidades")
    public ResponseEntity<Unidad> agregarUnidad(@Valid @RequestBody UnidadRequest req) {
        return ResponseEntity.ok(academicoService.agregarUnidad(req));
    }

    @PatchMapping("/materias/{idMateria}/profesor/{idProfesor}")
    public ResponseEntity<Materia> cambiarProfesor(@PathVariable Long idMateria, @PathVariable Long idProfesor) {
        return ResponseEntity.ok(academicoService.cambiarProfesorMateria(idMateria, idProfesor));
    }

    // HU-ADM-04: Generaciones 
    @PostMapping("/generaciones")
    public ResponseEntity<Generacion> crearGeneracion(@Valid @RequestBody GeneracionRequest req) {
        return ResponseEntity.ok(academicoService.crearGeneracion(req));
    }

    // HU-ADM-05 y HU-ADM-06: Grupos y avance 
    @PostMapping("/grupos")
    public ResponseEntity<Grupo> crearGrupo(@Valid @RequestBody GrupoRequest req) {
        return ResponseEntity.ok(academicoService.crearGrupo(req));
    }

    @GetMapping("/grupos/avance")
    public ResponseEntity<List<AvanceGrupoResponse>> verAvanceTodosLosGrupos() {
        return ResponseEntity.ok(academicoService.consultarAvanceTodosLosGrupos());
    }

    @GetMapping("/grupos/{idGrupo}/avance")
    public ResponseEntity<AvanceGrupoResponse> verAvanceGrupo(@PathVariable Long idGrupo) {
        return ResponseEntity.ok(academicoService.consultarAvanceGrupo(idGrupo));
    }
}