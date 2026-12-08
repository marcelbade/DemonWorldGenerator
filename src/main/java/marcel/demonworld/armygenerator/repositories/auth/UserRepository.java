package marcel.demonworld.armygenerator.repositories.auth;


import marcel.demonworld.armygenerator.entities.auth.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Repository containing the queries for the user  class.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    /**
     * Method triggers the SQL query to find by a user by the username.
     *
     * @param userName A String containing the username.
     * @return an instance of the optional class containing a user, if they exist.
     */
    @Query("SELECT u FROM User u WHERE u.userName = :passedUserName")
    Optional<User> findByUserName(@Param("passedUserName") String userName);

    /**
     * Method triggers the SQL query to return all usernames within the DB.
     *
     * @return a list of Strings representing the user name.
     */
    @Query("SELECT u.userName FROM User u")
    List<String> findAllUserNames();

    /**
     * Method triggers the SQL query to set the "displayDeleteConfirmation" flag for a user.
     *
     * @param displayDeleteDialog is true, if the user wants the UI to display a confirmation dialogue before every deletion.
     * @param userName            a String representing the username.
     */
    @Modifying
    @Transactional
    @Query(value = "UPDATE app_users set displayDeleteConfirmation = :displayDeleteDialog  where userName = :userName;", nativeQuery = true)
    void setDisplayDeleteConfirmation(@Param("displayDeleteDialog") Boolean displayDeleteDialog, @Param("userName") String userName);

    /**
     * Method triggers the SQL query to set the "displayOverrideDialog" flag for a user.
     *
     * @param displayOverrideDialog is true, if the user wants the UI to display a confirmation dialogue before every update.
     * @param userName              a String representing the username.
     */
    @Modifying
    @Transactional
    @Query(value = "UPDATE app_users set displayOverrideConfirmation = :displayOverrideConfirmation where userName = :userName;", nativeQuery = true)
    void setDisplayOverrideConfirmation(@Param("displayOverrideConfirmation") Boolean displayOverrideDialog, @Param("userName") String userName);

}
    