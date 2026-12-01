package fr.fms.spring_proj.dao;

import fr.fms.spring_proj.entities.Article;
import fr.fms.spring_proj.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    List<Article> findByBrand(String brand);
    List<Article> findByBrandContains(String brand);
    List<Article> findByBrandAndPrice(String brand, double price);
    @Query("select A from Article A where A.brand like %:x% and A.price > :y")
    List<Article> searchArticles(@Param("x") String brandContain, @Param("y")double priceSup);
    List<Article> findByNameAndBrand(String name, String brand);
    List<Article> findByCategory(Category category);
    Article findByName(String name);
}
