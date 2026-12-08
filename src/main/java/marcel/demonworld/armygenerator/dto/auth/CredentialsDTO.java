package marcel.demonworld.armygenerator.dto.auth;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * DTO class represents the credentials supplies by user when logging into their account.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CredentialsDTO {

    private String userName;
    private char[] password;

}
