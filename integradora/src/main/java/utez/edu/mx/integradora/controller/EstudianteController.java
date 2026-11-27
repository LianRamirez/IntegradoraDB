package utez.edu.mx.integradora.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utez.edu.mx.integradora.model.calificacion.Calificacion;
import utez.edu.mx.integradora.model.estudiante.Estudiante;
import utez.edu.mx.integradora.service.AcademicoService;
import utez.edu.mx.integradora.service.CalificacionService;

import java.util.List;

@RestController
@RequestMapping("/api/estudiante")
public class EstudianteController {

    private final AcademicoService academicoService;
    private final CalificacionService calificacionService;

    public EstudianteController(AcademicoService academicoService, CalificacionService calificacionService) {
        this.academicoService = academicoService;
        this.calificacionService = calificacionService;
    }

    // HU-EST-01: Información del estudiante 
    @GetMapping("/{idEstudiante}/perfil")
    public ResponseEntity<Estudiante> verPerfil(@PathVariable Long idEstudiante) {
        return ResponseEntity.ok(academicoService.consultarEstudiante(idEstudiante));
    }

    // HU-EST-02: Historial de calificaciones 
    @GetMapping("/{idEstudiante}/historial")
    public ResponseEntity<List<Calificacion>> verHistorial(@PathVariable Long idEstudiante) {
        return ResponseEntity.ok(calificacionService.historialEstudiante(idEstudiante));
    }
}