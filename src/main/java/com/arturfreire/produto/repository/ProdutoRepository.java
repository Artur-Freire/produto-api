package com.arturfreire.produto.repository;

import com.arturfreire.produto.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    boolean existsByMarcaIgnoreCaseAndModeloIgnoreCase(String marca, String modelo);
    boolean existsByMarcaIgnoreCaseAndModeloIgnoreCaseAndIdNot(String marca, String modelo, Long id);
}
