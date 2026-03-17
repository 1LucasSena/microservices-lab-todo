package com.lucassena.service_tasks;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tasks")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TasksEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String title;
  private String email;
  private LocalDateTime dueDate;

  private boolean notified;

  public TasksEntity(TasksRequest taskRequest) {
    this.title = taskRequest.title();
    this.email = taskRequest.email();
    this.dueDate = taskRequest.dueDate();
    this.notified = taskRequest.notified();
  }

}