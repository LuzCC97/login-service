package pe.utp.eventos.login.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.utp.eventos.login.domain.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
