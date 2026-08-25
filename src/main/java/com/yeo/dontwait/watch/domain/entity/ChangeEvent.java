package com.yeo.dontwait.watch.domain.entity;

import com.yeo.dontwait.watch.domain.enums.ChangeType;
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
import java.util.Map;
import java.util.UUID;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "change_event")
public class ChangeEvent {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Enumerated(EnumType.STRING)
  @Column(length = 20, nullable = false)
  private ChangeType changeType;    // ADDED, UPDATED, AVAILABLE

  @Column(nullable = false)
  private LocalDateTime detectedAt;

  @JdbcTypeCode(SqlTypes.JSON)
  @Column(columnDefinition = "jsonb", nullable = false)
  private Map<String, Object> changeDetail;

  @ManyToOne
  @JoinColumn(name = "watch_id", nullable = false)
  private Watch watch;

  @ManyToOne
  @JoinColumn(name = "previous_snapshot_id")
  private WatchSnapshot previousSnapshot;

  @ManyToOne
  @JoinColumn(name = "current_snapshot_id", nullable = false)
  private WatchSnapshot currentSnapshot;

}
