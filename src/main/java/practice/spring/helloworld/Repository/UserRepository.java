package practice.spring.helloworld.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import practice.spring.helloworld.models.User;

import java.util.Optional;

// CRUD - Create Read Update Delete
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
