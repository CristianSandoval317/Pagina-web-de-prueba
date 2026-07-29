package mx.aragon.unam.larse.model.perfil;

import jakarta.persistence.*;
import lombok.*;
import mx.aragon.unam.larse.model.usuario.UsuarioEntity;

import java.time.LocalDateTime;

@Entity
@Table(name = "cambios_perfil_pendientes")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CambioPerfilPendienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private UsuarioEntity usuario;

    @Column(length = 100)
    private String nombres;

    @Column(name = "ap_paterno", length = 100)
    private String apPaterno;

    @Column(name = "ap_materno", length = 100)
    private String apMaterno;

    @Column(length = 20)
    private String telefono;

    @Column(columnDefinition = "TEXT")
    private String biografia;

    @Column(columnDefinition = "TEXT")
    private String formacion;

    @Column(columnDefinition = "TEXT")
    private String especialidades;

    @Column(name = "foto_url")
    private String fotoUrl;

    @Column(name = "fecha_solicitud", nullable = false)
    private LocalDateTime fechaSolicitud;

    @Column(length = 20, nullable = false)
    private String estado; // PENDIENTE | APROBADO | RECHAZADO
}