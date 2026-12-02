package dev.rafaelsimionato.gestao_vagas.modules.candidate.repositories;

import dev.rafaelsimionato.gestao_vagas.modules.candidate.entities.ApplyJobEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplyJobRepository extends JpaRepository<ApplyJobEntity, java.util.UUID> {
}
