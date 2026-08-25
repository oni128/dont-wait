package com.yeo.dontwait.notification.domain.repository;

import com.yeo.dontwait.notification.domain.entity.NotificationChannel;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationChannelRepository extends JpaRepository<NotificationChannel, UUID> {

}
