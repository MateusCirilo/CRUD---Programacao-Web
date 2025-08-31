package com.atividade.demo.domain.cliente;

import org.springframework.data.jpa.repository.JpaRepository;

import com.atividade.demo.entities.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{
    
}
