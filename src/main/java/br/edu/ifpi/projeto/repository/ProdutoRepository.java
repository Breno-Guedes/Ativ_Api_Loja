package br.edu.ifpi.projeto.repository;

import br.edu.ifpi.projeto.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {}
