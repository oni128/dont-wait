package com.yeo.dontwait.scrap.domain.repository;

import com.yeo.dontwait.scrap.domain.entity.ScrapeTarget;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScrapeTargetRepository extends JpaRepository<ScrapeTarget, UUID> {

}
