package br.eng.ricardoperes.srvcliente.repository;

import br.eng.ricardoperes.srvcliente.model.ClienteModel;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ClienteRepository  extends JpaRepository<ClienteModel, UUID> {
    boolean existsByNome(String nome);
}
