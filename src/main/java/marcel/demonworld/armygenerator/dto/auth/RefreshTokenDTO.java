package marcel.demonworld.armygenerator.dto.auth;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * A data transfer object class that describes a refresh token - a long-lived token generated to request a new authentication
 * tokens from the server whenever the current one expires. The expiration time of the refresh set tokens is set in the
 * application properties file.
 * Refresh token are sent via a custom cookie in the HTTP response header to secure them.
 */
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class RefreshTokenDTO {
    private Long id;
    private UserDTO user;
    private String refreshToken;
    private Instant expirationDate;

}
