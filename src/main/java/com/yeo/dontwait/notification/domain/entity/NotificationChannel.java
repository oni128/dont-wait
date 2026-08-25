package com.yeo.dontwait.notification.domain.entity;

import com.yeo.dontwait.notification.domain.enums.NotificationType;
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
import java.util.UUID;

@Entity
@Table(name = "notification_channel")
public class NotificationChannel {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Enumerated(EnumType.STRING)
  @Column(length = 20, nullable = false)
  private NotificationType type;    // EMAIL

  @Column(nullable = false)
  private String destination;

  @ManyToOne
  @JoinColumn(name = "watch_id", nullable = false)
  private Watch watch;


}
