package marcel.demonworld.armygenerator.repositories.auth;

import marcel.demonworld.armygenerator.entities.auth.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository containing the queries for the RefreshToken class.
 */
@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {


    /**
     * Method fires the SQL query to find a refresh token via the token string.
     *
     * @param refreshTokenString a String containing a UUID.
     * @return an Optional instance containing the refresh token if it exists.
     */
    @Query(value = "SELECT r FROM refreshtokens WHERE r.token = :refreshTokenString;", nativeQuery = true)
    Optional<RefreshToken> findByTokenString(@Param("refreshTokenString") String refreshTokenString);


}
