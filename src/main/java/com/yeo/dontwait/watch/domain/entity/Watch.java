package com.yeo.dontwait.watch.domain.entity;

import com.yeo.dontwait.scrap.domain.entity.ScrapeTarget;
import com.yeo.dontwait.watch.domain.enums.WatchStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "watch")
public class Watch {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(columnDefinition = "TEXT", nullable = false)
  private String content;

  private UUID userId;

  @Enumerated(EnumType.STRING)
  @Column(length = 10, nullable = false)
  private WatchStatus status; // ACTIVE, PAUSED, DELETED

  @Column(nullable = false)
  private LocalDateTime createdAt;

  @ManyToOne
  @JoinColumn(name = "scrape_target_id", nullable = false)
  private ScrapeTarget scrapeTarget;

}
