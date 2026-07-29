package mx.aragon.unam.larse.model.educacion;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import mx.aragon.unam.larse.model.usuario.UsuarioEntity;

@Entity(name = "educacion")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EducacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    @JsonBackReference
    private UsuarioEntity usuario;

    @Column(length = 150)
    private String grado;

    @Column(length = 200)
    private String institucion;

    private Integer anio;
}
