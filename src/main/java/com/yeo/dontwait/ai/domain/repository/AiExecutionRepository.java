package com.yeo.dontwait.ai.domain.repository;

import com.yeo.dontwait.ai.domain.entity.AiExecution;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AiExecutionRepository extends JpaRepository<AiExecution, UUID> {

}
