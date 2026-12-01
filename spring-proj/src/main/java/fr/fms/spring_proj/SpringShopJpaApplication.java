package fr.fms.spring_proj;

import fr.fms.spring_proj.dao.ArticleRepository;
import fr.fms.spring_proj.dao.CategoryRepository;
import fr.fms.spring_proj.entities.Article;
import fr.fms.spring_proj.entities.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Sort;

@SpringBootApplication
public class SpringShopJpaApplication implements CommandLineRunner {
    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public SpringShopJpaApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringShopJpaApplication.class, args);
    }

    @Override
    public void run(String... args) {
        /*
            Tutorial
         */
        /*
        articleRepository.deleteAll();
        categoryRepository.deleteAll();
        //categoryRepository.save(new Category("Smartphone"));
        Category tablette = categoryRepository.save(new Category("Tablette"));
        Category PC = categoryRepository.save(new Category("PC"));
        Category smartphone = categoryRepository.save(new Category("Smartphone"));

        articleRepository.save(new Article("GalaxyS42", "Samsung", 1000, smartphone));
        articleRepository.save(new Article("IPhone 28 Perfect Pro Max Super", "Apple", 2000,smartphone));
        articleRepository.save(new Article("SpaceTab", "Samsung", 100, tablette));
        articleRepository.save(new Article("ePad", "Apple", 99.99, tablette));
        articleRepository.save(new Article("R510", "Asus", 2000, PC));
        articleRepository.save(new Article("F2200X", "MSI", 1000, PC));

        for(Article article : articleRepository.findByBrand("Samsung")) {
            System.out.println(article);
        }
        for(Article article : articleRepository.findByBrandContains("sung")) {
            System.out.println(article);
        }
        for(Article article : articleRepository.findByBrandAndPrice("Samsung", 1001)) {
            System.out.println(article);
        }
        for(Article article : articleRepository.searchArticles("sung", 100)) {
            System.out.println(article);
        }
        */
        /*
         Exercice 1.2 : Trouver 2 moyens pour récupérer et afficher sur la console un article en base
         puis, dans un second temps, afficher tous les articles en base.
         */
        Article article = articleRepository.findById(5L).orElse(null);
        System.out.println(article);

        for(Article monArticle : articleRepository.findAll()) {
            System.out.println(monArticle);
        }
        /*
         Exercice 1.3 : Ajouter une méthode qui permette de renvoyer tous les articles contenants
         telle description et telle marque.
         */
        for(Article monArticleNameAndDescription : articleRepository.findByNameAndBrand("GalaxyS42", "Samsung")) {
            System.out.println(monArticleNameAndDescription);
        }

        /*
         Exercice
         1.4 : Ajouter une méthode qui permet de supprimer un article à partir de l’id
        */
        /*
        Article articleTest = articleRepository.save(new Article("Test", "Test", 100, null));
        articleRepository.deleteById(articleTest.getId());
        */
        /*
        Exercice 1.5 : Ajouter une méthode qui permet de mettre à jour un article à partir de l’id
         */
        Article articleUpdate = articleRepository.findById(1l).orElse(null);
        if(articleUpdate!=null) {
            System.out.println(articleUpdate);
            articleUpdate.setName("GalaxyS56");
            articleRepository.save(articleUpdate);
            System.out.println(articleUpdate);
        }
        /*
        Exercice 1.6 : Ajouter des moyens pour afficher les noms des catégories classés par ordre
        croissant puis décroissant
        */
        for(Article monArticle : articleRepository.findAll(Sort.by("name").ascending())) {
            System.out.println(monArticle);
        }
        for(Article monArticle : articleRepository.findAll(Sort.by("name").descending())) {
            System.out.println(monArticle);
        }
        /*
        Exercice 1.7 : Ajouter une méthode de votre choix
        */
        Category category = categoryRepository.findById(1l).orElse(null);
        for(Article monArticle : articleRepository.findByCategory(category)) {
            System.out.println(monArticle);
        }
    }
}
