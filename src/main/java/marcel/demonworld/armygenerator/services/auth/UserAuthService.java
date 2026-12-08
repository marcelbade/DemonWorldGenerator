package marcel.demonworld.armygenerator.services.auth;


import lombok.RequiredArgsConstructor;
import marcel.demonworld.armygenerator.dto.auth.CredentialsDTO;
import marcel.demonworld.armygenerator.dto.auth.SignUpDTO;
import marcel.demonworld.armygenerator.dto.auth.UserDTO;
import marcel.demonworld.armygenerator.entities.auth.User;
import marcel.demonworld.armygenerator.exceptions.AppException;
import marcel.demonworld.armygenerator.mapperImplementations.UserMapper;
import marcel.demonworld.armygenerator.repositories.auth.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.CharBuffer;
import java.util.List;
import java.util.Optional;

/**
 * Service contains methods for the user authentication.
 */
@RequiredArgsConstructor
@Service
public class UserAuthService {

    private final UserRepository repo;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;


    /**
     * Method attempts to log in a user. Method attempts to find user in the DB and checks the supplied pw.
     * If the user is not found or the password is incorrect, then the corresponding exception is
     * returned via the ExceptionHandler.
     * If the user is found and the supplied password is correct, then the corresponding UserDTO
     * is returned.
     *
     * @param credentialsDTO login Data supplied by user.
     * @return a user DTO if the user is found and pw is correct.
     */
    public UserDTO loginUser(CredentialsDTO credentialsDTO) {
        User user = repo.findByUserName(credentialsDTO.getUserName())
                .orElseThrow(() -> new AppException("Unknown user", HttpStatus.NOT_FOUND));

        if (user.getIsDeleted()) {
            throw new AppException("user deleted", HttpStatus.NOT_FOUND);
        }

        if (passwordEncoder.matches(CharBuffer.wrap(credentialsDTO.getPassword()), user.getPassword())) {
            return userMapper.entityToDTO(user);
        }
        throw new AppException("Invalid password", HttpStatus.BAD_REQUEST);
    }

    /**
     * Method attempts to register user by first checking if they already exist, then
     * saving the user in the DB if the answer is false.
     *
     * @param signUpDTO login data supplied by user.
     * @return UserDTO of the newly registered user.
     */
    public UserDTO registerUser(SignUpDTO signUpDTO) {
        Optional<User> optionalUser = repo.findByUserName(signUpDTO.getUserName());

        if (optionalUser.isPresent()) {
            throw new AppException("Login already exists", HttpStatus.BAD_REQUEST);
        }

        User user = userMapper.signUpDtoToEntity(signUpDTO);
        user.setPassword(passwordEncoder.encode(CharBuffer.wrap(signUpDTO.getPassword())));

        User savedUser = repo.save(user);

        return userMapper.entityToDTO(savedUser);
    }


    /**
     * Method attempts to update a user's password.
     * If the user is not found or the new password is identical to the old one, then the corresponding exception is
     * returned via the ExceptionHandler.
     * If the user is found and the supplied password is correct then the password is updated.
     * is returned.
     *
     * @param credentials a dto representing the user's credentials (username + password).
     */
    public void updatePassword(CredentialsDTO credentials) {

        Optional<User> optionalUser = repo.findByUserName(credentials.getUserName());
        if (optionalUser.isPresent()) {
            throw new AppException("User does not exist!", HttpStatus.BAD_REQUEST);
        }

        String encodedPW = passwordEncoder.encode(CharBuffer.wrap(credentials.getPassword()));

        if (encodedPW.equals(optionalUser.get().getPassword())) {
            throw new AppException("new password must differ from current password!", HttpStatus.FOUND);
        }

        optionalUser.get().setPassword(encodedPW);
        repo.save(optionalUser.get());
    }

    /**
     * Method attempts to delete a user.
     * If the user is not found then the corresponding exception is returned via the ExceptionHandler.
     * If the user is found they are deleted by setting the isDeleted flag in the DB to true.
     *
     * @param userName a String representing the username.
     */
    public void deleteUser(String userName) {

        User user = repo
                .findByUserName(userName)
                .orElseThrow(() -> new AppException("user not found", HttpStatus.NOT_FOUND));

        user.setIsDeleted(true);
        repo.save(user);
    }

    /**
     * Method attempts to give a user the admin role.
     * If the user is not found then the corresponding exception is returned via the ExceptionHandler.
     * If the user is found the isAdmin flag in the DB to true.
     *
     * @param userName a String representing the username.
     */
    public void upgradeUserToAdmin(String userName) {
        User user = repo
                .findByUserName(userName)
                .orElseThrow(() -> new AppException("user not found", HttpStatus.NOT_FOUND));

        user.setIsAdmin(true);
        repo.save(user);
    }


    /**
     * Method attempts to revoke a user's admin role.
     * If the user is not found then the corresponding exception is returned via the ExceptionHandler.
     * If the user is found the isAdmin flag in the DB to false.
     *
     * @param userName a String representing the username.
     */
    public void downgradeAdminToUser(String userName) {
        User user = repo
                .findByUserName(userName)
                .orElseThrow(() -> new AppException("user not found", HttpStatus.NOT_FOUND));

        user.setIsAdmin(false);
        repo.save(user);
    }

    /**
     * Method attempts to find a user by his username.
     * If the user is not found then the corresponding exception is returned via the ExceptionHandler.
     * If the user is found, a UserDTO with their information is returned.
     *
     * @param userName a String representing the username.
     * @return UserDTO obejct with the user's information.
     */
    public UserDTO findByUsername(String userName) {
        User user = repo
                .findByUserName(userName)
                .orElseThrow(() -> new AppException("Unknown user", HttpStatus.NOT_FOUND));

        return userMapper.entityToDTO(user);
    }

    /**
     * Method attempts to find a user by his username.
     * If the user is not found then the corresponding exception is returned via the ExceptionHandler.
     * If the user is found, a User entity with their information is returned.
     *
     * @param userName a String representing the username.
     * @return User entity obejct with the user's information.
     */
    public User findEntityByUsername(String userName) {

        return repo
                .findByUserName(userName)
                .orElseThrow(() -> new AppException("Unknown user", HttpStatus.NOT_FOUND));
    }


    /**
     * Method attempts to give a user the owner role.
     * If the user is not found then the corresponding exception is returned via the ExceptionHandler.
     * If the user is found the isOwner flag in the DB to true.
     *
     * @param userName a String representing the username.
     */
    public void upgradeUserToOwner(String userName) {
        User user = repo
                .findByUserName(userName)
                .orElseThrow(() -> new AppException("user not found", HttpStatus.NOT_FOUND));

        user.setIsAdmin(false);
        user.setIsOwner(true);

        repo.save(user);
    }

    /**
     * Method returns a list of all usernames in the DB.
     *
     * @return List<String> containing all usernames.
     */
    public List<String> findAllUsers() {
        return repo.findAllUserNames(); //
    }


}