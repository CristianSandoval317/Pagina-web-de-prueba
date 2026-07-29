package mx.aragon.unam.larse.model.proyecto;

import jakarta.persistence.*;
import lombok.*;

@Entity(name = "imagenes_proyecto")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ImagenProyectoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "proyecto_id", nullable = false)
    private ProyectoEntity proyecto;

    @Column(name = "url_imagen", nullable = false)
    private String urlImagen;

    @Column(name = "alt_text", length = 255)
    private String altText;

    @Column(name = "caption", length = 255)
    private String caption;
}
