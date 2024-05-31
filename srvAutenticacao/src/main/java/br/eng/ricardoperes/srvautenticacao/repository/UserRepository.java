package br.eng.ricardoperes.srvautenticacao.repository;

import br.eng.ricardoperes.srvautenticacao.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserRepository extends JpaRepository<User, String> {
    @Query("from users where nmLogin = :login")
    UserDetails findByLogin(@Param("login") String login);
}
