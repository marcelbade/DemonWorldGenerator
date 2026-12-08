package marcel.demonworld.armygenerator.dto.auth;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * DTO class represents a user.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDTO {

    private String userName;
    private String password;
    private Boolean isAdmin;
    private Boolean isOwner;
    private Boolean isDeleted;
    private String accessToken;
    private String emailAddress;
    private Boolean displayDeleteConfirmation;
    private Boolean displayOverrideConfirmation;
}
