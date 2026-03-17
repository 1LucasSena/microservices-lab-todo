package com.lucassena.service_tasks;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TasksRepository extends JpaRepository<TasksEntity, Long> {

  List<TasksEntity> findByDueDateBeforeAndNotifiedFalse(LocalDateTime deadline);
}
