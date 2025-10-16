package com.atividade.aula6.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.atividade.aula6.domain.Cliente;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> { 

}
