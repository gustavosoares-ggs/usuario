package com.Gustavo.usuario.infrastructure.repository;

import com.Gustavo.aprendendospring.infrastruture.entity.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
}
