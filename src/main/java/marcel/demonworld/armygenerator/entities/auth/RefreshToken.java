package marcel.demonworld.armygenerator.entities.auth;


import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
@ToString
@Table(name = "refreshtokens")
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "userId", referencedColumnName = "id")
    private User user;

    @Column(name = "token", columnDefinition = "text", nullable = false)
    private String token;

    @Column(name = "expirationDate", columnDefinition = "timestamp")
    private Instant expirationDate;

}
