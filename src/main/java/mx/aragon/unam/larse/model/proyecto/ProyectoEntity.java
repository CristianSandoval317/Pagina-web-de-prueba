package mx.aragon.unam.larse.model.proyecto;

import jakarta.persistence.*;
import lombok.*;
import mx.aragon.unam.larse.model.usuario.UsuarioEntity;
import com.fasterxml.jackson.annotation.JsonBackReference;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "proyectos")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProyectoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(length = 100, nullable = false)
    private String categoria;

    @Column(name = "descripcion_corta", length = 255)
    private String descripcionCorta;

    @Column(name = "descripcion_larga", columnDefinition = "TEXT")
    private String descripcionLarga;

    @Column(columnDefinition = "TEXT")
    private String objetivo;

    @Column(columnDefinition = "TEXT")
    private String tecnologias;

    @Column(columnDefinition = "TEXT")
    private String equipo;

    @Column(length = 50)
    private String duracion;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoProyecto estado;

    @Column(name = "porcentaje_avance")
    private Double porcentajeAvance;

    @Column(columnDefinition = "TEXT")
    private String logros;

    @Column(columnDefinition = "TEXT")
    private String desafios;

    @Column(name = "imagen_principal")
    private String imagenPrincipal;

    @Column(name = "fecha_publicacion")
    private LocalDate fechaPublicacion;

    @Column(name = "pdf_url")
    private String pdfUrl;

    @Column(name = "estado_aprobacion", length = 20)
    @Builder.Default
    private String estadoAprobacion = "BORRADOR";

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    @ManyToOne
    @JoinColumn(name = "autor_id", nullable = true)
    @JsonBackReference
    private UsuarioEntity autor;

    @OneToMany(mappedBy = "proyecto", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ImagenProyectoEntity> imagenes = new ArrayList<>();

    // ← NUEVO: colaboradores (ESTUDIANTE asignado)
    @ManyToMany
    @JoinTable(
            name = "proyecto_colaboradores",
            joinColumns = @JoinColumn(name = "proyecto_id"),
            inverseJoinColumns = @JoinColumn(name = "usuario_id")
    )
    @Builder.Default
    private List<UsuarioEntity> colaboradores = new ArrayList<>();
}