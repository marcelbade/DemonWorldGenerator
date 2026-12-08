package marcel.demonworld.armygenerator.security;


import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import marcel.demonworld.armygenerator.dto.auth.UserDTO;
import marcel.demonworld.armygenerator.services.auth.UserAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Base64;
import java.util.Collections;

/**
 * Service co
 */
@RequiredArgsConstructor
@Component
public class JwtAccessTokenService {

    @Value("${security.jwt.token.secret-key}")
    private String secretKey;

    @Value("${access.token.time}")
    private long accessTokenDurationMs; // JetBrains issue, field is used

    @Autowired
    private UserAuthService userService; // JetBrains issue, field is used

    @PostConstruct
    protected void init() { //
        secretKey = Base64.getEncoder().encodeToString(secretKey.getBytes());
    }


    /**
     * Method creates a JWT for a user with a lifetime of 1 hour.
     *
     * @param user DTO representing the user
     * @return A JSON Web Token (an instance of the JWT class)
     */
    public String createToken(UserDTO user) {

        return JWT.create()
                .withIssuer(user.getUserName())
                .withIssuedAt(Instant.now())
                .withExpiresAt(Instant.now().plusMillis(accessTokenDurationMs))
                .sign(Algorithm.HMAC256(secretKey));
    }

    /**
     * Method validates a JWT.
     *
     * @param token The JWT
     * @return a new UsernamePasswordAuthenticationToken instance.
     */
    public Authentication validateToken(String token) {

        Algorithm algorithm = Algorithm.HMAC256(secretKey);
        JWTVerifier verifier = JWT.require(algorithm).build();
        DecodedJWT decoded = verifier.verify(token);

        UserDTO user = userService.findByUsername(decoded.getIssuer());

        return new UsernamePasswordAuthenticationToken(user, null, Collections.emptyList());
    }

}
