package com.example.BaoziStore.repository;

import com.example.BaoziStore.Model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
