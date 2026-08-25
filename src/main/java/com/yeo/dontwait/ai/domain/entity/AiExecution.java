package com.yeo.dontwait.ai.domain.entity;

import com.yeo.dontwait.ai.domain.enums.AiExecutionStatus;
import com.yeo.dontwait.watch.domain.entity.Watch;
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
@Table(name = "ai_execution")
public class AiExecution {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  private String reasonSummary;

  @Column(length = 20, nullable = false)
  private String model;

  @Column(length = 20, nullable = false)
  private String promptVersion;

  @Enumerated(EnumType.STRING)
  @Column(length = 10, nullable = false)
  private AiExecutionStatus status; // SUCCESS, FAILED

  @Column(length = 50)
  private String errorType;

  @Column(columnDefinition = "TEXT")
  private String errorMessage;

  @Column(nullable = false)
  private LocalDateTime startedAt;

  @Column(nullable = false)
  private LocalDateTime finishedAt;

  @ManyToOne
  @JoinColumn(name = "watch_id", nullable = false)
  private Watch watch;

}
