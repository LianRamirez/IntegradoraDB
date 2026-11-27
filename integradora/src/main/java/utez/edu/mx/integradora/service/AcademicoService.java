package utez.edu.mx.integradora.service;

import org.springframework.stereotype.Service;
import utez.edu.mx.integradora.DTO.*;
import utez.edu.mx.integradora.exception.GlobalException;
import utez.edu.mx.integradora.model.carrera.Carrera;
import utez.edu.mx.integradora.model.carrera.Generacion;
import utez.edu.mx.integradora.model.estudiante.EstadoEstudiante;
import utez.edu.mx.integradora.model.estudiante.Estudiante;
import utez.edu.mx.integradora.model.grupo.EstatusGrupo;
import utez.edu.mx.integradora.model.grupo.Grupo;
import utez.edu.mx.integradora.model.materia.Materia;
import utez.edu.mx.integradora.model.materia.Unidad;
import utez.edu.mx.integradora.model.profesor.Profesor;
import utez.edu.mx.integradora.model.usuario.Rol;
import utez.edu.mx.integradora.model.usuario.Usuario;
import utez.edu.mx.integradora.repository.calificacion.CalificacionRepository;
import utez.edu.mx.integradora.repository.carrera.CarreraRepository;
import utez.edu.mx.integradora.repository.carrera.GeneracionRepository;
import utez.edu.mx.integradora.repository.estudiante.EstudianteRepository;
import utez.edu.mx.integradora.repository.grupo.GrupoRepository;
import utez.edu.mx.integradora.repository.materia.MateriaRepository;
import utez.edu.mx.integradora.repository.materia.UnidadRepository;
import utez.edu.mx.integradora.repository.profesor.ProfesorRepository;
import utez.edu.mx.integradora.repository.usuario.UsuarioRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AcademicoService {

    private final UsuarioRepository usuarioRepo;
    private final ProfesorRepository profesorRepo;
    private final CarreraRepository carreraRepo;
    private final GeneracionRepository generacionRepo;
    private final MateriaRepository materiaRepo;
    private final UnidadRepository unidadRepo;
    private final GrupoRepository grupoRepo;
    private final EstudianteRepository estudianteRepo;
    private final CalificacionRepository calificacionRepo;

    public AcademicoService(UsuarioRepository usuarioRepo, ProfesorRepository profesorRepo,
                            CarreraRepository carreraRepo, GeneracionRepository generacionRepo,
                            MateriaRepository materiaRepo, UnidadRepository unidadRepo,
                            GrupoRepository grupoRepo, EstudianteRepository estudianteRepo,
                            CalificacionRepository calificacionRepo) {
        this.usuarioRepo = usuarioRepo;
        this.profesorRepo = profesorRepo;
        this.carreraRepo = carreraRepo;
        this.generacionRepo = generacionRepo;
        this.materiaRepo = materiaRepo;
        this.unidadRepo = unidadRepo;
        this.grupoRepo = grupoRepo;
        this.estudianteRepo = estudianteRepo;
        this.calificacionRepo = calificacionRepo;
    }

    // HU-ADM-01: Usuarios del sistema 
    public Usuario iniciarSesion(LoginRequest req) {
        Usuario u = usuarioRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new GlobalException("Credenciales incorrectas"));

        if (!u.getPasswordHash().equals(req.getPassword())) {
            throw new GlobalException("Credenciales incorrectas");
        }
        if (Boolean.FALSE.equals(u.getActivo())) {
            throw new GlobalException("El usuario está desactivado y no puede ingresar");
        }
        return u;
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepo.findAll();
    }

    public Usuario registrarUsuario(UsuarioRequest req) {
        if (usuarioRepo.existsByEmail(req.getEmail())) {
            throw new GlobalException("El email ya existe");
        }
        Rol rolAsignado = (req.getRol() != null) ? req.getRol() : Rol.ADMINISTRATIVO;

        if (rolAsignado != Rol.ADMINISTRATIVO) {
            throw new GlobalException("No es posible registrar este rol desde este apartado; debe darse de alta desde su módulo correspondiente");
        }

        Usuario u = new Usuario();
        u.setEmail(req.getEmail());
        u.setPasswordHash(req.getPassword());
        u.setRol(Rol.ADMINISTRATIVO);
        u.setActivo(true);
        u.setCreadoEn(LocalDateTime.now());
        return usuarioRepo.save(u);
    }

    public Usuario actualizarUsuario(Long idUsuario, UsuarioUpdateRequest req) {
        Usuario u = usuarioRepo.findById(idUsuario)
                .orElseThrow(() -> new GlobalException("Usuario no encontrado"));

        if (!u.getEmail().equalsIgnoreCase(req.getEmail()) && usuarioRepo.existsByEmail(req.getEmail())) {
            throw new GlobalException("El email ya está en uso por otro usuario");
        }

        if (req.getRol() == Rol.PROFESOR && !profesorRepo.existsByUsuarioId(idUsuario)) {
            throw new GlobalException("No se puede asignar rol PROFESOR porque el usuario no tiene un registro de profesor vinculado");
        }
        if (req.getRol() == Rol.ESTUDIANTE && !estudianteRepo.existsByUsuarioId(idUsuario)) {
            throw new GlobalException("No se puede asignar rol ESTUDIANTE porque el usuario no tiene un registro de estudiante vinculado");
        }

        u.setEmail(req.getEmail());
        u.setRol(req.getRol());
        if (req.getPassword() != null && !req.getPassword().isBlank()) {
            u.setPasswordHash(req.getPassword());
        }
        return usuarioRepo.save(u);
    }

    public Usuario cambiarEstadoUsuario(Long idUsuario, Boolean activo) {
        Usuario u = usuarioRepo.findById(idUsuario)
                .orElseThrow(() -> new GlobalException("Usuario no encontrado"));
        u.setActivo(activo);
        return usuarioRepo.save(u);
    }

    //  Profesores 
    public Profesor registrarProfesor(ProfesorRequest req) {
        if (usuarioRepo.existsByEmail(req.getEmail())) {
            throw new GlobalException("El email ya existe");
        }
        if (profesorRepo.existsByNumeroEmpleado(req.getNumeroEmpleado())) {
            throw new GlobalException("El número de empleado ya existe");
        }

        Usuario u = new Usuario();
        u.setEmail(req.getEmail());
        u.setPasswordHash(req.getPassword());
        u.setRol(Rol.PROFESOR);
        u.setActivo(true);
        u.setCreadoEn(LocalDateTime.now());
        u = usuarioRepo.save(u);

        Profesor p = new Profesor();
        p.setUsuario(u);
        p.setNumeroEmpleado(req.getNumeroEmpleado());
        p.setNombre(req.getNombre());
        p.setApellidoPaterno(req.getApellidoPaterno());
        p.setApellidoMaterno(req.getApellidoMaterno());
        p.setTelefono(req.getTelefono());
        return profesorRepo.save(p);
    }

    //HU-ADM-03: Carreras, materias y plan por cuatrimestre 
    public Carrera crearCarrera(CarreraRequest req) {
        if (carreraRepo.existsByClave(req.getClave())) {
            throw new GlobalException("La clave de carrera ya existe");
        }
        Carrera c = new Carrera();
        c.setNombre(req.getNombre());
        c.setDuracionCuatrimestres(req.getDuracionCuatrimestres());
        c.setClave(req.getClave().toUpperCase());
        return carreraRepo.save(c);
    }

    public Materia crearMateria(MateriaRequest req) {
        Carrera c = carreraRepo.findById(req.getIdCarrera())
                .orElseThrow(() -> new GlobalException("Carrera no encontrada"));
        Profesor p = profesorRepo.findById(req.getIdProfesor())
                .orElseThrow(() -> new GlobalException("Profesor no encontrado"));

        if (req.getCuatrimestre() > c.getDuracionCuatrimestres()) {
            throw new GlobalException("El cuatrimestre excede la duración de la carrera");
        }

        Materia m = new Materia();
        m.setCarrera(c);
        m.setProfesor(p);
        m.setNombre(req.getNombre());
        m.setCuatrimestre(req.getCuatrimestre());
        m.setClave(req.getClave());
        Materia guardada = materiaRepo.save(m);

        for (int i = 1; i <= req.getCantidadUnidades(); i++) {
            Unidad u = new Unidad();
            u.setMateria(guardada);
            u.setNumeroUnidad(i);
            u.setNombre("Unidad " + i);
            unidadRepo.save(u);
        }

        return guardada;
    }

    public Unidad agregarUnidad(UnidadRequest req) {
        Materia m = materiaRepo.findById(req.getIdMateria())
                .orElseThrow(() -> new GlobalException("Materia no encontrada"));
        if (unidadRepo.existsByMateriaIdAndNumeroUnidad(m.getId(), req.getNumeroUnidad())) {
            throw new GlobalException("Esa unidad ya existe en la materia");
        }
        Unidad u = new Unidad();
        u.setMateria(m);
        u.setNumeroUnidad(req.getNumeroUnidad());
        u.setNombre(req.getNombre() != null ? req.getNombre() : "Unidad " + req.getNumeroUnidad());
        return unidadRepo.save(u);
    }

    public Materia cambiarProfesorMateria(Long idMateria, Long idNuevoProfesor) {
        Materia m = materiaRepo.findById(idMateria)
                .orElseThrow(() -> new GlobalException("Materia no encontrada"));
        Profesor p = profesorRepo.findById(idNuevoProfesor)
                .orElseThrow(() -> new GlobalException("Profesor no encontrado"));
        m.setProfesor(p);
        return materiaRepo.save(m);
    }

    // HU-ADM-04: Generaciones 
    public Generacion crearGeneracion(GeneracionRequest req) {
        Carrera c = carreraRepo.findById(req.getIdCarrera())
                .orElseThrow(() -> new GlobalException("Carrera no encontrada"));
        Generacion gen = new Generacion();
        gen.setCarrera(c);
        gen.setNombre(req.getNombre());
        gen.setFechaInicio(req.getFechaInicio());
        return generacionRepo.save(gen);
    }

    // HU-ADM-05: Grupos 
    public Grupo crearGrupo(GrupoRequest req) {
        Generacion gen = generacionRepo.findById(req.getIdGeneracion())
                .orElseThrow(() -> new GlobalException("Generación no encontrada"));
        Grupo g = new Grupo();
        g.setGeneracion(gen);
        g.setLetra(req.getLetra().toUpperCase());
        g.setCuatrimestreActual(1);
        g.setEstatus(EstatusGrupo.ACTIVO);
        return grupoRepo.save(g);
    }

    //HU-ADM-06: Consulta de avance de grupos 
    public List<AvanceGrupoResponse> consultarAvanceTodosLosGrupos() {
        return grupoRepo.findAll().stream()
                .map(grupo -> consultarAvanceGrupo(grupo.getId()))
                .toList();
    }

    public AvanceGrupoResponse consultarAvanceGrupo(Long idGrupo) {
        Grupo g = grupoRepo.findById(idGrupo)
                .orElseThrow(() -> new GlobalException("Grupo no encontrado"));
        Long idCarrera = g.getGeneracion().getCarrera().getId();

        List<Estudiante> activos = estudianteRepo.findByGrupoIdAndEstado(g.getId(), EstadoEstudiante.ACTIVO);
        List<Materia> materiasDelCuatri = materiaRepo.findByCarreraIdAndCuatrimestre(idCarrera, g.getCuatrimestreActual());

        long totalUnidadesCuatri = unidadRepo.countByMateriaCarreraIdAndMateriaCuatrimestre(idCarrera, g.getCuatrimestreActual());
        long requeridas = (long) activos.size() * totalUnidadesCuatri;

        long capturadas = calificacionRepo.countByGrupoIdAndCuatrimestreCursadoAndEstudianteEstadoAndCalificacionIsNotNull(
                g.getId(), g.getCuatrimestreActual(), EstadoEstudiante.ACTIVO);

        List<FaltanteUnidadResponse> faltantes = new ArrayList<>();

        if (g.getEstatus() == EstatusGrupo.ACTIVO) {
            for (Materia m : materiasDelCuatri) {
                List<Unidad> unidades = unidadRepo.findByMateriaIdOrderByNumeroUnidadAsc(m.getId());
                String nombreProfesor = m.getProfesor().getNombre() + " " + m.getProfesor().getApellidoPaterno();

                for (Unidad u : unidades) {
                    long calificadosEnUnidad = 0;
                    for (Estudiante est : activos) {
                        boolean yaCalificada = calificacionRepo
                                .existsByEstudianteIdAndUnidadIdAndGrupoIdAndCalificacionIsNotNull(
                                        est.getId(), u.getId(), g.getId());
                        if (yaCalificada) {
                            calificadosEnUnidad++;
                        }
                    }

                    long pendientes = activos.size() - calificadosEnUnidad;
                    if (pendientes > 0) {
                        faltantes.add(new FaltanteUnidadResponse(
                                m.getId(),
                                m.getNombre(),
                                nombreProfesor,
                                u.getId(),
                                u.getNumeroUnidad(),
                                u.getNombre(),
                                pendientes,
                                activos.size()
                        ));
                    }
                }
            }
        }

        List<String> nombresMaterias = materiasDelCuatri.stream().map(Materia::getNombre).toList();
        boolean completas = (g.getEstatus() == EstatusGrupo.CONCLUIDO) || (requeridas > 0 && capturadas >= requeridas);

        return new AvanceGrupoResponse(
                g.getId(),
                g.getGeneracion().getCarrera().getNombre(),
                g.getGeneracion().getNombre(),
                g.getLetra(),
                g.getCuatrimestreActual(),
                g.getEstatus().name(),
                completas,
                capturadas,
                requeridas,
                nombresMaterias,
                faltantes
        );
    }

    // HU-ADM-02: Estudiantes (padrón escolar) 
    public Estudiante registrarEstudiante(EstudianteRequest req) {
        if (usuarioRepo.existsByEmail(req.getEmail())) {
            throw new GlobalException("El email de contacto ya existe");
        }
        if (estudianteRepo.existsByMatricula(req.getMatricula())) {
            throw new GlobalException("La matrícula o folio ya existe");
        }

        Grupo g = grupoRepo.findById(req.getIdGrupo())
                .orElseThrow(() -> new GlobalException("El grupo especificado no existe"));
        if (g.getEstatus() != EstatusGrupo.ACTIVO) {
            throw new GlobalException("No se pueden inscribir estudiantes en un grupo concluido");
        }

        Usuario u = new Usuario();
        u.setEmail(req.getEmail());
        u.setPasswordHash(req.getPassword());
        u.setRol(Rol.ESTUDIANTE);
        u.setActivo(true);
        u.setCreadoEn(LocalDateTime.now());
        u = usuarioRepo.save(u);

        Estudiante e = new Estudiante();
        e.setUsuario(u);
        e.setGrupo(g);
        e.setMatricula(req.getMatricula().toUpperCase());
        e.setNombre(req.getNombre());
        e.setApellidoPaterno(req.getApellidoPaterno());
        e.setApellidoMaterno(req.getApellidoMaterno());
        e.setTelefono(req.getTelefono());
        e.setEstado(EstadoEstudiante.ACTIVO);
        return estudianteRepo.save(e);
    }

    public List<Estudiante> listarEstudiantes(EstadoEstudiante estado) {
        if (estado != null) {
            return estudianteRepo.findByEstado(estado);
        }
        return estudianteRepo.findAll();
    }

    public Estudiante buscarEstudiantePorMatricula(String matricula) {
        return estudianteRepo.findByMatricula(matricula.toUpperCase())
                .orElseThrow(() -> new GlobalException("No existe ningún estudiante con la matrícula: " + matricula));
    }

    public Estudiante cambiarEstadoEstudiante(Long idEstudiante, EstadoEstudiante nuevoEstado) {
        Estudiante e = estudianteRepo.findById(idEstudiante)
                .orElseThrow(() -> new GlobalException("Estudiante no encontrado"));
        e.setEstado(nuevoEstado);

        Usuario u = e.getUsuario();
        u.setActivo(nuevoEstado == EstadoEstudiante.ACTIVO);
        usuarioRepo.save(u);

        return estudianteRepo.save(e);
    }

    // Consultas para Profesor y Estudiante 
    public List<Grupo> obtenerGruposProfesor(Long idProfesor) {
        return grupoRepo.findGruposActivosPorProfesor(idProfesor);
    }

    public List<Estudiante> obtenerEstudiantesDeGrupo(Long idGrupo) {
        return estudianteRepo.findByGrupoIdAndEstado(idGrupo, EstadoEstudiante.ACTIVO);
    }

    public Estudiante consultarEstudiante(Long idEstudiante) {
        return estudianteRepo.findById(idEstudiante)
                .orElseThrow(() -> new GlobalException("Estudiante no encontrado"));
    }
}