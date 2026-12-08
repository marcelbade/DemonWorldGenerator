package marcel.demonworld.armygenerator.mappingInterfaces;

import marcel.demonworld.armygenerator.dto.auth.RefreshTokenDTO;
import marcel.demonworld.armygenerator.entities.auth.RefreshToken;

/**
 * Interface describing a mapper that maps RefreshTokenDTO objects to RefreshToken objects and vice versa.
 */
public interface RefreshTokenMapper {

    RefreshTokenDTO mapEntityToDto(RefreshToken refreshToken);

    RefreshToken mapDtoToEntity(RefreshTokenDTO refreshTokenDTO);
}
