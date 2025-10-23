package votaciones.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "partido_politico")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class PartidoPolitico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 120)
    private String nombre;

    @Column(nullable = false, unique = true, length = 20)
    private String sigla;
}
