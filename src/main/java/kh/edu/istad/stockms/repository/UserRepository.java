package kh.edu.istad.restapi.repository;

import kh.edu.istad.restapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    //    Native SQL Query vs JPQL
    @Query(
            value = """
                    SELECT EXISTS (
                      SELECT u.id
                        FROM User AS u
                        WHERE u.username = :username
                    )
                    """,
            nativeQuery = false
    )
    boolean checkUsername(String username);

    /**
     * SELECT EXISTS(
     * SELECT *
     * FROM m2_users
     * WHERE id =
     * );
     */
    boolean existsByUsername(String username);

    //    Expect result - Single -> Optional<SingleObject>
    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameAndIsActive(String username, boolean active);


    //    Expected result -> List
    List<User> findAllByIsActive(Boolean active);
}
