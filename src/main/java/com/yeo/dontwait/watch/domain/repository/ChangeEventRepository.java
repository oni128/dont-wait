package com.yeo.dontwait.watch.domain.repository;

import com.yeo.dontwait.watch.domain.entity.ChangeEvent;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChangeEventRepository extends JpaRepository<ChangeEvent, UUID> {

}
