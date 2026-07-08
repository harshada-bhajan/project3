package com.RBU.project3.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.RBU.project3.Entities.Category;
import com.RBU.project3.Entities.Task;
import com.RBU.project3.Entities.User;

public interface CategoryRepository extends JpaRepository<Category, Long>{
	public User findByUserId(Long userId);

	public List<Task> findTaskByUserId(Long userId);
	public List<Category> findCategoryByUserId(Long userId);
}
