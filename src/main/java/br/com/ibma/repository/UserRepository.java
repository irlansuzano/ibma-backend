package br.com.ibma.repository;

import br.com.ibma.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    List<User> findByMinistryId(Long ministryId);
    boolean existsByCpf(String cpf);
}
