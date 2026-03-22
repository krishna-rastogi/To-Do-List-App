package com.app.ToDoList.repository;

import com.app.ToDoList.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
