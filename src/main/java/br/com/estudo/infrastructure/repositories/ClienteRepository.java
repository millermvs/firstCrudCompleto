package br.com.estudo.infrastructure.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.estudo.domain.entities.Cliente;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

	@Query("""
			SELECT c FROM Cliente c
			WHERE c.nome ILIKE :pnome

			""")
	List<Cliente> findNome(@Param("pnome") String nome);

}
