package br.com.infortecnicos.apirestfull_spring_boot.repositories;

import br.com.infortecnicos.apirestfull_spring_boot.models.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    List<Cliente> findByNomeLike(String prefix);
}
