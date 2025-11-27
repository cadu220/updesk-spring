package com.hesk.updesk.repository;

import com.hesk.updesk.models.ModeloChamado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModeloChamadoRepository extends JpaRepository<ModeloChamado, Long> {
}
