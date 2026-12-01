package fr.fms.spring_proj.dao;

import fr.fms.spring_proj.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
