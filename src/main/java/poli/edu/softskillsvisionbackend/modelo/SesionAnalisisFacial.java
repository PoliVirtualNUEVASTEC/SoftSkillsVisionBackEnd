package poli.edu.softskillsvisionbackend.modelo;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "sesion_analisis_facial")
@Getter
@Setter
public class SesionAnalisisFacial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_sesion_analisis_facial;

    @ManyToOne
    @JoinColumn(
            name = "id_entrevista",
            foreignKey = @ForeignKey(name = "fk_sesion_entrevista")
    )
    private Entrevista entrevista;

    private String modeloIA_version;
    private LocalDate fechaInicioAnalisis;
    private LocalDate fechaFinAnalisis;
    private String estado;
    private String observaciones;
}
