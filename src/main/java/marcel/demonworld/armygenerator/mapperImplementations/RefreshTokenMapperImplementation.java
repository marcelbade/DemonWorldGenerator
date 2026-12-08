package marcel.demonworld.armygenerator.mapperImplementations;

import marcel.demonworld.armygenerator.dto.auth.RefreshTokenDTO;
import marcel.demonworld.armygenerator.entities.auth.RefreshToken;
import marcel.demonworld.armygenerator.mappingInterfaces.RefreshTokenMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

/**
 * Implementation for the RefreshTokenMapper interface.
 */
@Component
@Primary
public class RefreshTokenMapperImplementation implements RefreshTokenMapper {

    @Autowired
    UserMapper userMapper;

    /**
     * Method takes a RefreshToken object and constructs a RefreshTokenDTO with the same values. Note:
     * a RefreshTokenDTO does not have an ID property, so this property is not copied into the new DTO.
     *
     * @param refreshToken a RefreshToken object
     * @return a RefreshTokenDTO with the same values for all attributes
     */
    @Override
    public RefreshTokenDTO mapEntityToDto(RefreshToken refreshToken) {
        return RefreshTokenDTO.builder()
                .refreshToken(refreshToken.getToken())
                .user(userMapper.entityToDTO(refreshToken.getUser()))
                .expirationDate(refreshToken.getExpirationDate())
                .build();
    }


    /**
     * Method takes a refreshTokenDTO object and constructs a RefreshToken with the same values. Note:
     * a RefreshTokenDTO does not have an ID property, so this property is not copied into the new entity.
     *
     * @param refreshTokenDTO a RefreshToken object
     * @return a RefreshTokenDTO with the same values for all attributes
     */
    @Override
    public RefreshToken mapDtoToEntity(RefreshTokenDTO refreshTokenDTO) {
        return RefreshToken.builder()
                .token(refreshTokenDTO.getRefreshToken())
                .user(userMapper.dtoToEntity(refreshTokenDTO.getUser()))
                .expirationDate(refreshTokenDTO.getExpirationDate())
                .build();
    }
}
