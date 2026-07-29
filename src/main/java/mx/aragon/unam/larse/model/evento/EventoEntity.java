package mx.aragon.unam.larse.model.evento;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "eventos")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EventoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(name = "descripcion_corta", length = 255)
    private String descripcionCorta;

    @Column(name = "descripcion_larga", columnDefinition = "TEXT")
    private String descripcionLarga;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "ENUM('VISITA','CONFERENCIA')")
    private TipoEvento evento;

    @Column(name = "fecha_eventos")
    private LocalDate fechaEventos;

    @Column(name = "imagen_principal", length = 255)
    private String imagenPrincipal;

    @OneToMany(mappedBy = "evento", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<EventoImagenEntity> galeria;
}
