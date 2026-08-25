package com.yeo.dontwait.scrap.domain.entity;

import com.yeo.dontwait.scrap.domain.enums.ScrapeTargetStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "scrape_target")
public class ScrapeTarget {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(columnDefinition = "TEXT", nullable = false)
  private String url;

  @Column(length = 10, nullable = false)
  private ScrapeTargetStatus status;    // ACTIVE, PAUSED

  private LocalDateTime lastScrapedAt;

  private LocalDateTime nextScrapedAt;

  @Column(nullable = false)
  private LocalDateTime createdAt;

}
