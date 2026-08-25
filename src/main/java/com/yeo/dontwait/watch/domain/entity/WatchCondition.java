package com.yeo.dontwait.watch.domain.entity;

import com.yeo.dontwait.watch.domain.enums.ConditionOperator;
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
@Table(name = "watch_condition")
public class WatchCondition {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(length = 50, nullable = false)
  private String conditionKey;

  @Enumerated(EnumType.STRING)
  @Column(length = 20, nullable = false)
  private ConditionOperator operator; // EQ, NE, GT, GTE, LT, LTE, CONTAINS
  @Column(nullable = false)
  private String value;

  @ManyToOne
  @JoinColumn(name = "watch_id", nullable = false)
  private Watch watch;


}
