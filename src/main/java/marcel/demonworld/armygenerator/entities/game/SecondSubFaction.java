package marcel.demonworld.armygenerator.entities.game;

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
@Table(name = "second_subfactions")
public class SecondSubFaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "factionId", columnDefinition = "text")
    private Faction faction;

    @Column(name = "secondSubFaction", columnDefinition = "text")
    private String secondSubFaction;

}
