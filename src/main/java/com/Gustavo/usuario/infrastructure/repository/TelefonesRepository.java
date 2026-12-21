package com.Gustavo.usuario.infrastructure.repository;

import com.Gustavo.aprendendospring.infrastruture.entity.Telefones;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelefonesRepository extends JpaRepository<Telefones, Long> {
}
