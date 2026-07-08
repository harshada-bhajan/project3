package com.RBU.project3.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.RBU.project3.Entities.Task;

public interface TaskRepository extends JpaRepository<Task, Long>{

	public List<Task> findTaskByUserId(Long userId);

}
