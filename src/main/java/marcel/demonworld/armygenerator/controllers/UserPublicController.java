package marcel.demonworld.armygenerator.controllers;


import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import marcel.demonworld.armygenerator.dto.auth.CredentialsDTO;
import marcel.demonworld.armygenerator.dto.auth.SignUpDTO;
import marcel.demonworld.armygenerator.dto.auth.UserDTO;
import marcel.demonworld.armygenerator.security.JwtAccessTokenService;
import marcel.demonworld.armygenerator.security.RefreshTokenService;
import marcel.demonworld.armygenerator.services.auth.UserAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Class contains the REST APIs for user authentication that do not require a prior authentication and are completely
 * public: login and register.
 */
@RestController
@RequestMapping("/public/user")
public class UserPublicController {

    @Autowired
    private UserAuthService userAuthService;

    @Autowired
    private JwtAccessTokenService jwtAccessTokenService;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @Value("${refresh.token.time}")
    long refreshTokenDurationMs;

    /**
     * Method logs in the user by authenticating the user's credentials (username and password).
     * On a successful authentication, an HTTP response with
     * the following data is sent:
     * A response body with a user data transfer object (dto), containing the user information:
     * - username
     * - hashed password
     * - idAdmin and isOwner flag, representing additional roles.
     * - is deleted flag
     * - a short-lived authentication token
     * - the user's email address
     * - displayDeleteConfirmation flag: a flag for a user setting (display a confirmation dialogue for deletions)
     * - displayOverrideConfirmation flag: a flag for a user setting (display a confirmation dialogue for updating)
     * An HTTP header containing a long-lived refresh token in the form of a http-only, secure cookie (refreshToken_demonWorld)
     * <p>
     * If the authentication fails, an app exception is thrown and an HTTP status code is returned to the client.
     * The staus code is either unknown user (if user was not found in DB or was deleted) or
     * bad request if the password was incorrect.
     *
     * @param credentialsDTO data transfer object containing the principal's credentials, i.e. username and password.
     * @return an HTTP servletResponse with the code 201 containing the user DTO and the cookie in the header.
     */
    @PostMapping("/login")
    public ResponseEntity<UserDTO> login(@RequestBody CredentialsDTO credentialsDTO, HttpServletResponse servletResponse) {

        UserDTO userDto = userAuthService.loginUser(credentialsDTO);
        userDto.setAccessToken(jwtAccessTokenService.createToken(userDto));

        Cookie cookie = new Cookie(
                "refreshToken_demonWorld",
                //  refresh token string
                refreshTokenService.createRefreshToken(credentialsDTO.getUserName()).getRefreshToken()
        );

        // set the max age for the cookie (in seconds) to the duration of the refresh token
        cookie.setMaxAge(Math.toIntExact(refreshTokenDurationMs / 1000));
        cookie.setSecure(true);
        cookie.setHttpOnly(true);
        servletResponse.addCookie(cookie);

        return ResponseEntity.ok(userDto);
    }

    /**
     * Method registers a new user. The HTTP Request must contain a username, a password and email address. If the username
     * is already present in the DB, an HTTP status (bad request) is returned. Otherwise, the user is created and a response
     * containing an object of type userDTO is returned.
     *
     * @param newUser A JSON corresponding to a SignUpDTO object.
     * @return an HTTP servletResponse with the code 201 containing the user DTO.
     */

    // TODO: Confirm existence of mail address via automatic email!
    @PostMapping("/register")
    public ResponseEntity<UserDTO> register(@RequestBody @Valid SignUpDTO newUser) {
        UserDTO createdUser = userAuthService.registerUser(newUser);

        return ResponseEntity.ok(createdUser);
    }

    @GetMapping("/allUserNames")
    public List<String> allUserNames() {
        return userAuthService.findAllUsers();
    }

}
