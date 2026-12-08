package marcel.demonworld.armygenerator.mapperImplementations;

import marcel.demonworld.armygenerator.dto.auth.SignUpDTO;
import marcel.demonworld.armygenerator.dto.auth.UserDTO;
import marcel.demonworld.armygenerator.entities.auth.User;
import marcel.demonworld.armygenerator.mappingInterfaces.UserMapperInterface;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.Arrays;


/**
 * Implementation for the UserMapper interface.
 */
@Component
@Primary
public class UserMapper implements UserMapperInterface {


    /**
     * Method takes a User object and constructs a UserDTO with the same values. Note:
     * a UserDTO does not have an ID property, so this property is not copied into the new entity.
     *
     * @param user a RefreshToken object
     * @return a UserDTO with the same values for all attributes
     */
    @Override
    public UserDTO entityToDTO(User user) {

        return UserDTO.builder()
                .userName(user.getUserName())
                .password(user.getPassword())
                .emailAddress(user.getEmailAddress())
                .isAdmin(user.getIsAdmin())
                .isOwner(user.getIsOwner())
                .isDeleted(user.getIsDeleted())
                .displayDeleteConfirmation(user.getDisplayDeleteConfirmation())
                .displayOverrideConfirmation(user.getDisplayOverrideConfirmation())
                .build();
    }

    /**
     * Method takes a SignUpDTO object and constructs a User with the same values. Note:
     * a SignUpDTO does not have an ID property, so this property is not copied and instead the ID property is set to null.
     * This is possible because the DB fields this attribute (the primary key) with an auto_increment.
     *
     * @param dto a RefreshToken object
     * @return a User with the same values for all attributes
     */
    @Override
    public User signUpDtoToEntity(SignUpDTO dto) {
        return User.builder()
                .id(null)
                .userName(dto.getUserName())
                .password(Arrays.toString(dto.getPassword()))
                .emailAddress(dto.getEmailAddress())
                .isAdmin(false)
                .isOwner(false)
                .isDeleted(false)
                .displayDeleteConfirmation(true)
                .displayOverrideConfirmation(true)
                .build();
    }

    /**
     * Method takes a UserDTO object and constructs a User with the same values. Note:
     * a UserDTO does not have an ID property, so this property is not copied and instead the ID property is set to null.
     * This is possible because the DB fields this attribute (the primary key) with an auto_increment.
     *
     * @param dto a RefreshToken object
     * @return a User with the same values for all attributes
     */
    @Override
    public User dtoToEntity(UserDTO dto) {
        return User.builder()
                .id(null)
                .userName(dto.getUserName())
                .password(dto.getPassword())
                .emailAddress(dto.getEmailAddress())
                .isAdmin(dto.getIsAdmin())
                .isOwner(dto.getIsOwner())
                .isDeleted(dto.getIsDeleted())
                .displayDeleteConfirmation(dto.getDisplayDeleteConfirmation())
                .displayOverrideConfirmation(dto.getDisplayOverrideConfirmation())
                .build();
    }
}
