package utez.edu.mx.integradora.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utez.edu.mx.integradora.DTO.CalificacionRequest;
import utez.edu.mx.integradora.model.calificacion.Calificacion;
import utez.edu.mx.integradora.model.estudiante.Estudiante;
import utez.edu.mx.integradora.model.grupo.Grupo;
import utez.edu.mx.integradora.service.AcademicoService;
import utez.edu.mx.integradora.service.CalificacionService;

import java.util.List;

@RestController
@RequestMapping("/api/profesor")
public class ProfesorController {

    private final AcademicoService academicoService;
    private final CalificacionService calificacionService;

    public ProfesorController(AcademicoService academicoService, CalificacionService calificacionService) {
        this.academicoService = academicoService;
        this.calificacionService = calificacionService;
    }

    // HU-PRO-01: Grupos del cuatrimestre actual
    @GetMapping("/{idProfesor}/grupos-activos")
    public ResponseEntity<List<Grupo>> misGruposActivos(@PathVariable Long idProfesor) {
        return ResponseEntity.ok(academicoService.obtenerGruposProfesor(idProfesor));
    }

    @GetMapping("/grupos/{idGrupo}/estudiantes")
    public ResponseEntity<List<Estudiante>> estudiantesDelGrupo(@PathVariable Long idGrupo) {
        return ResponseEntity.ok(academicoService.obtenerEstudiantesDeGrupo(idGrupo));
    }

    // HU-PRO-02: Captura de calificaciones por unidad 
    @PostMapping("/calificaciones")
    public ResponseEntity<Calificacion> calificar(@Valid @RequestBody CalificacionRequest req) {
        return ResponseEntity.ok(calificacionService.registrarCalificacion(req));
    }
}