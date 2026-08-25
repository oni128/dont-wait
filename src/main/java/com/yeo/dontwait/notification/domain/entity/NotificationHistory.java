package com.yeo.dontwait.notification.domain.entity;

import com.yeo.dontwait.notification.domain.enums.NotificationStatus;
import com.yeo.dontwait.watch.domain.entity.ChangeEvent;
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
@Table(name = "notification_history")
public class NotificationHistory {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Enumerated(EnumType.STRING)
  @Column(length = 10, nullable = false)
  private NotificationStatus status; // PENDING, SUCCESS, FAILED

  @Column(columnDefinition = "TEXT")
  private String errorMessage;

  private LocalDateTime sentAt;

  @Column(nullable = false)
  private LocalDateTime createdAt;

  @ManyToOne
  @JoinColumn(name = "notification_channel_id", nullable = false)
  private NotificationChannel notificationChannel;

  @ManyToOne
  @JoinColumn(name = "change_event_id", nullable = false)
  private ChangeEvent changeEvent;


}
