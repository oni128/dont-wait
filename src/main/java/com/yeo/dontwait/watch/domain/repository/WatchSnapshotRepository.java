package com.yeo.dontwait.watch.domain.repository;

import com.yeo.dontwait.watch.domain.entity.WatchSnapshot;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WatchSnapshotRepository extends JpaRepository<WatchSnapshot, UUID> {

}
