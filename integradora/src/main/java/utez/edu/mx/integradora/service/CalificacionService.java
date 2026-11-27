package utez.edu.mx.integradora.service;

import org.springframework.stereotype.Service;
import utez.edu.mx.integradora.DTO.CalificacionRequest;
import utez.edu.mx.integradora.exception.GlobalException;
import utez.edu.mx.integradora.model.calificacion.Calificacion;
import utez.edu.mx.integradora.model.estudiante.EstadoEstudiante;
import utez.edu.mx.integradora.model.estudiante.Estudiante;
import utez.edu.mx.integradora.model.grupo.EstatusGrupo;
import utez.edu.mx.integradora.model.grupo.Grupo;
import utez.edu.mx.integradora.model.materia.Materia;
import utez.edu.mx.integradora.model.materia.Unidad;
import utez.edu.mx.integradora.repository.calificacion.CalificacionRepository;
import utez.edu.mx.integradora.repository.estudiante.EstudianteRepository;
import utez.edu.mx.integradora.repository.grupo.GrupoRepository;
import utez.edu.mx.integradora.repository.materia.UnidadRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CalificacionService {

    private final CalificacionRepository calificacionRepo;
    private final EstudianteRepository estudianteRepo;
    private final UnidadRepository unidadRepo;
    private final GrupoRepository grupoRepo;

    public CalificacionService(CalificacionRepository calificacionRepo, EstudianteRepository estudianteRepo,
                               UnidadRepository unidadRepo, GrupoRepository grupoRepo) {
        this.calificacionRepo = calificacionRepo;
        this.estudianteRepo = estudianteRepo;
        this.unidadRepo = unidadRepo;
        this.grupoRepo = grupoRepo;
    }

    //HU-PRO-02: Captura de calificaciones por unidad y avance automático
    public Calificacion registrarCalificacion(CalificacionRequest req) {
        Estudiante est = estudianteRepo.findById(req.getIdEstudiante())
                .orElseThrow(() -> new GlobalException("Estudiante no encontrado"));
        Unidad unidad = unidadRepo.findById(req.getIdUnidad())
                .orElseThrow(() -> new GlobalException("Unidad no encontrada"));

        Materia mat = unidad.getMateria();
        Grupo grupo = est.getGrupo();

        if (est.getEstado() != EstadoEstudiante.ACTIVO) {
            throw new GlobalException("El estudiante no está activo");
        }
        if (grupo.getEstatus() != EstatusGrupo.ACTIVO) {
            throw new GlobalException("El grupo ya concluyó todos sus cuatrimestres");
        }
        if (mat.getProfesor().getId() != req.getIdProfesor()) {
            throw new GlobalException("No tienes permiso para calificar esta materia");
        }
        if (mat.getCarrera().getId() != grupo.getGeneracion().getCarrera().getId() ||
            !mat.getCuatrimestre().equals(grupo.getCuatrimestreActual())) {
            throw new GlobalException("La materia no corresponde al cuatrimestre actual del grupo (" + grupo.getCuatrimestreActual() + "°)");
        }

        Calificacion cal = calificacionRepo
                .findByEstudianteIdAndUnidadIdAndGrupoId(est.getId(), unidad.getId(), grupo.getId())
                .orElse(new Calificacion());

        cal.setEstudiante(est);
        cal.setUnidad(unidad);
        cal.setGrupo(grupo);
        cal.setCuatrimestreCursado(grupo.getCuatrimestreActual());
        cal.setCalificacion(req.getCalificacion());
        cal.setFechaCaptura(LocalDateTime.now());

        Calificacion guardada = calificacionRepo.save(cal);

        verificarYAvanzarGrupo(grupo);

        return guardada;
    }

    private void verificarYAvanzarGrupo(Grupo grupo) {
        List<Estudiante> activos = estudianteRepo.findByGrupoIdAndEstado(grupo.getId(), EstadoEstudiante.ACTIVO);
        if (activos.isEmpty()) return;

        Long idCarrera = grupo.getGeneracion().getCarrera().getId();
        long totalUnidadesCuatri = unidadRepo.countByMateriaCarreraIdAndMateriaCuatrimestre(
                idCarrera, grupo.getCuatrimestreActual());

        long calificacionesEsperadas = (long) activos.size() * totalUnidadesCuatri;

        long calificacionesRegistradas = calificacionRepo
                .countByGrupoIdAndCuatrimestreCursadoAndEstudianteEstadoAndCalificacionIsNotNull(
                        grupo.getId(), grupo.getCuatrimestreActual(), EstadoEstudiante.ACTIVO);

        if (calificacionesEsperadas > 0 && calificacionesRegistradas >= calificacionesEsperadas) {
            int duracionCarrera = grupo.getGeneracion().getCarrera().getDuracionCuatrimestres();
            if (grupo.getCuatrimestreActual() < duracionCarrera) {
                grupo.setCuatrimestreActual(grupo.getCuatrimestreActual() + 1);
            } else {
                grupo.setEstatus(EstatusGrupo.CONCLUIDO);
                for (Estudiante e : activos) {
                    e.setEstado(EstadoEstudiante.EGRESADO);
                }
                estudianteRepo.saveAll(activos);
            }
            grupoRepo.save(grupo);
        }
    }

    //HU-EST-02: Historial académico 
    public List<Calificacion> historialEstudiante(Long idEstudiante) {
        return calificacionRepo.findByEstudianteIdOrderByCuatrimestreCursadoAsc(idEstudiante);
    }
}