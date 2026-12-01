package fr.fms.spring_proj;

import fr.fms.spring_proj.dao.ArticleRepository;
import fr.fms.spring_proj.dao.CategoryRepository;
import fr.fms.spring_proj.entities.Article;
import fr.fms.spring_proj.entities.Category;
import fr.fms.spring_proj.exception.EmptyArrayException;
import fr.fms.spring_proj.utils.DisplayTable;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Sort;

import java.util.Scanner;

@SpringBootApplication
public class SpringTpShop implements CommandLineRunner {
    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public SpringTpShop(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(fr.fms.spring_proj.SpringShopJpaApplication.class, args);
    }

    @Override
    public void run(String... args) throws EmptyArrayException {
        System.out.println("1: Afficher tous les articles");
        DisplayTable<Article> displayTable = new DisplayTable<>(articleRepository.findAll());
        displayTable.show(new Scanner(System.in), "Que souhaitez vous faire ?");
    }

}
