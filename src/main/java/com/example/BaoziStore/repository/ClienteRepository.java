package com.example.BaoziStore.repository;

import com.example.BaoziStore.Model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
