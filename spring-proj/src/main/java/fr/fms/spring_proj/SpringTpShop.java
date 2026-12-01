package fr.fms.spring_proj;

import fr.fms.spring_proj.dao.ArticleRepository;
import fr.fms.spring_proj.dao.CategoryRepository;
import fr.fms.spring_proj.entities.Article;
import fr.fms.spring_proj.entities.Category;
import fr.fms.spring_proj.exception.EmptyArrayException;
import fr.fms.spring_proj.utils.DisplayTable;
import fr.fms.spring_proj.utils.InputUtils;
import fr.fms.spring_proj.utils.SearchTable;
import fr.fms.spring_proj.utils.StringUtils;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.util.List;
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

    public void afficherSansPagination(Scanner scanner) throws EmptyArrayException {
        List<Article> articles = articleRepository.findAll();
        DisplayTable<Article> displayTable = new DisplayTable<>(articles);
        displayTable.setItemsPerPage(articles.size());
        displayTable.show(scanner, "Que souhaitez vous faire ?");
    }

    public void afficherAvecPagination(Scanner scanner) throws EmptyArrayException {
        DisplayTable<Article> displayTable = new DisplayTable<>(articleRepository.findAll());
        displayTable.show(scanner, "Que souhaitez vous faire ?");
    }

    public void ajouterUnArticle(Scanner scanner) {
        System.out.println("Veuillez entrez le nom de l'article");
        String nomArticle = InputUtils.readNonEmptyLine(scanner);
        System.out.println("Veuillez entrez le nom de la marque de l'article");
        String marqueArticle = InputUtils.readNonEmptyLine(scanner);
        System.out.println("Veuillez entre le prix de l'article");
        String stringPrice = InputUtils.readMatchingRegex(scanner, "^[0-9]+(.)?[0-9]?[0-9]?$", "Veuillez entrer un nombre ex: 5000.55");
        Double price =  Double.valueOf(stringPrice);
        List<Category> categories = categoryRepository.findAll();
        for (Category category : categories) {
            System.out.println(category.getId() + " -> " + category.getName());
        }
        System.out.println("0 -> For none");
        int indexCategory = InputUtils.readInteger(scanner, 0, Integer.MAX_VALUE);
        Category category = categoryRepository.findById((long) indexCategory).orElse(null);
        Article article = new Article(nomArticle, marqueArticle, price, category);
        System.out.println("Résumé");
        System.out.println(article);
        System.out.println("Etes vous sur ? y/n");
        if(InputUtils.readBoolean(scanner)) {
            articleRepository.save(article);
        }
    }

    public void afficherUnArticle(Scanner scanner) throws EmptyArrayException {
        SearchTable<Article> searchTable = new SearchTable<>(articleRepository.findAll());
        String nomArticle = searchTable.show(scanner, "Quel article souhaitez");
        Article article = articleRepository.findById(Long.valueOf(nomArticle)).orElse(null);
        System.out.println(article);
        scanner.next();
    }

    public void supprimerUnArticle(Scanner scanner) throws EmptyArrayException {
        SearchTable<Article> searchTable = new SearchTable<>(articleRepository.findAll());
        String idArticle = searchTable.show(scanner, "Quel article souhaitez vous supprimez?" );
        if(idArticle!=null) {
            Article article = articleRepository.findById(Long.valueOf(idArticle)).orElse(null);
            if (article != null) {
                System.out.println("Etes vous sur de vouloir supprier l'article " + article);
                if (InputUtils.readBoolean(scanner)) {
                    articleRepository.delete(article);
                }
            }
        }
    }

    public void modifierUnArticle(Scanner scanner) throws EmptyArrayException {
        SearchTable<Article> searchTable = new SearchTable<>(articleRepository.findAll());
        String idArticle = searchTable.show(scanner, "Quel article souhaitez vous editez?" );
        if(idArticle!=null) {
            Article article = articleRepository.findById(Long.valueOf(idArticle)).orElse(null);
            if (article != null) {
                System.out.printf("1 - Nom (%s)\n", article.getName());
                System.out.printf("2 - Marque (%s)\n", article.getBrand());
                System.out.printf("3 - Prix (%s)\n", String.valueOf(article.getPrice()));
                System.out.printf("4 - Categorie (%s)\n", article.getCategory().getName());
                System.out.println("0 - Retour");
                int choix = InputUtils.readInteger(scanner, 0, 4);
                switch (choix) {
                    case 0:

                }

            }
        }
    }

    public void ajouterUneCategorie() {

    }

    public void afficherUneCategorie() {

    }

    public void supprimerUneCategorie() {

    }

    public void modifierUneCategorie() {

    }

    public void afficherTousLesArticlesDuneCategorie() {

    }

    @Override
    public void run(String... args) throws EmptyArrayException {
        Scanner scanner = new Scanner(System.in);
        String delimiter = StringUtils.repeat("*", 20);
        boolean continueProgram = true;
        while (continueProgram) {
            System.out.println("1: Afficher tous les articles sans Pagination");
            System.out.println("2: Afficher tous les articles avec Pagination");
            System.out.println(delimiter);
            System.out.println("3: Ajouter un article");
            System.out.println("4: Afficher un article");
            System.out.println("5: Supprimer un article");
            System.out.println("6: Modifier un article");
            System.out.println(delimiter);
            System.out.println("7: Ajouter une catégorie");
            System.out.println("8: Afficher une catégorie");
            System.out.println("9: Supprimer une catégorie");
            System.out.println("10: Mettre a jour une catégorie");
            System.out.println("11: Afficher tous les articles d'une catégorie");
            System.out.println(delimiter);
            System.out.println("12: Sortir du programme");
            int choix = InputUtils.readInteger(scanner, 1, 12);
            switch (choix) {
                case 1:
                    afficherSansPagination(scanner);
                    break;
                case 2:
                    afficherAvecPagination(scanner);
                    break;
                case 3:
                    ajouterUnArticle(scanner);
                    break;
                case 4:
                    afficherUnArticle(scanner);
                    break;
                case 5:
                    supprimerUnArticle(scanner);
                    break;
                case 6:
                    modifierUnArticle(scanner);
                    break;
                case 7:
                    ajouterUneCategorie();
                    break;
                case 8:
                    afficherUneCategorie();
                    break;
                case 9:
                    supprimerUneCategorie();
                    break;
                case 10:
                    modifierUneCategorie();
                    break;
                case 11:
                    afficherTousLesArticlesDuneCategorie();
                    break;


            }
        }
    }

}
