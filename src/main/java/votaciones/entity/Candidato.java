package votaciones.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "candidato")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Candidato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 160)
    private String nombreCompleto;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "partido_id")
    private PartidoPolitico partido;
}
