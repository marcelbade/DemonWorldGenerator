package marcel.demonworld.armygenerator.security;

import lombok.RequiredArgsConstructor;
import marcel.demonworld.armygenerator.dto.auth.RefreshTokenDTO;
import marcel.demonworld.armygenerator.entities.auth.RefreshToken;
import marcel.demonworld.armygenerator.entities.auth.User;
import marcel.demonworld.armygenerator.exceptions.AppException;
import marcel.demonworld.armygenerator.mappingInterfaces.RefreshTokenMapper;
import marcel.demonworld.armygenerator.repositories.auth.RefreshTokenRepository;
import marcel.demonworld.armygenerator.repositories.auth.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

/**
 * Class contains the business logic for refresh tokens.
 */
@RequiredArgsConstructor
@Service
public class RefreshTokenService {

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    RefreshTokenMapper refreshTokenMapper;


    @Value("${refresh.token.time}")
    long refreshTokenDurationMs;

    /**
     * Method creates a new refresh token for the supplied username. The existence of the user is checked against the DB
     * and if the user cannot be found, an App Exception is thrown and the HTTP status 404 is returned to the front end.
     * If the user does exist in the DB, the refesh token is created. A UUID is used as the unique token string.
     *
     * @param username a string representing a username.
     * @return a new refresh token DTO for the user.
     */
    public RefreshTokenDTO createRefreshToken(String username) {
        RefreshToken token = RefreshToken.builder()
                .expirationDate(Instant.now().plusMillis(refreshTokenDurationMs))
                .id(null)
                .user(userRepository.findByUserName(username).orElseThrow(() -> new AppException("Unknown user", HttpStatus.NOT_FOUND)))
                .token(UUID.randomUUID().toString()).build();

        refreshTokenRepository.save(token);

        return refreshTokenMapper.mapEntityToDto(token);
    }

    public void deleteRefreshToken(String username) {

        User user = userRepository.findByUserName(username).orElseThrow(() -> new AppException("User not found", HttpStatus.NOT_FOUND));
        refreshTokenRepository.deleteById(user.getId());
    }

    /**
     * Method finds a Refresh token via a refresh token's token string. The existence of the refresh token is checked against the DB
     * and if the token cannot be found, an App Exception is thrown and the HTTP status 404 is returned to the front end.
     * If the token does exist in the DB it is returned as a RefreshTokenDTO object.
     *
     * @param refreshTokenString A String containing an UUID.
     * @return The found refresh token as a RefreshTokenDTO object.
     */
    public RefreshTokenDTO findByTokenString(String refreshTokenString) {

        RefreshToken refreshToken = refreshTokenRepository.findByTokenString(refreshTokenString).orElseThrow(() -> new AppException("", HttpStatus.NOT_FOUND));

        return refreshTokenMapper.mapEntityToDto(refreshToken);
    }

    /**
     * Method deletes a refresh token from the DB.
     *
     * @param refreshToken The refresh token as a RefreshTokenDTO object.
     */
    public void deleteRefreshToken(RefreshTokenDTO refreshToken) {
        refreshTokenRepository.delete(refreshTokenMapper.mapDtoToEntity(refreshToken));
    }

    /**
     * Method checks whether the refresh token is not expired. If it expired, an App Exception is thrown and
     * the HTTP status 401 returned to the frontend.
     * If the refresh token is not expired, it i returned as a refresh token DTO.
     *
     * @param token a DTO containing an unverified refresh token.
     * @return a verified token, i.e. a token that is not expired.
     */
    public RefreshTokenDTO verifyExpiration(RefreshTokenDTO token) {
        if (token.getExpirationDate().compareTo(Instant.now()) < 0) {
            refreshTokenRepository.delete(refreshTokenMapper.mapDtoToEntity(token));
            throw new AppException("Refresh token expired. Please log in again.", HttpStatus.UNAUTHORIZED);
        }
        return token;
    }
}
