package br.com.infortecnicos.apirestfull_spring_boot.repositories;

import br.com.infortecnicos.apirestfull_spring_boot.models.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    List<Produto> findByNomeLike(String prefix);
}
