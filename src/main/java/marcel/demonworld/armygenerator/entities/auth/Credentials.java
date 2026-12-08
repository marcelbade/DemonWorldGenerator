package marcel.demonworld.armygenerator.entities.auth;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Credentials {

    // userName
    String name;
    char[] password;
}
