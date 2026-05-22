package com.hamdeen.expensetrackerapi.repositories;

import com.hamdeen.expensetrackerapi.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
