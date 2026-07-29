package mx.aragon.unam.larse.model.evento;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "eventos_imagenes")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EventoImagenEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "url_imagen", nullable = false, length = 255)
    private String urlImagen;

    @Column(length = 255)
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eventos_id", nullable = false)
    @JsonBackReference
    private EventoEntity evento;
}
