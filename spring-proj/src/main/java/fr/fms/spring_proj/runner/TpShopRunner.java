package fr.fms.spring_proj.runner;

import fr.fms.spring_proj.dao.ArticleRepository;
import fr.fms.spring_proj.dao.CategoryRepository;
import fr.fms.spring_proj.entities.Article;
import fr.fms.spring_proj.entities.Category;
import fr.fms.spring_proj.exception.EmptyArrayException;
import fr.fms.spring_proj.utils.ListUtils;
import fr.fms.spring_proj.utils.forms.Form;
import fr.fms.spring_proj.utils.forms.ListRowType;
import fr.fms.spring_proj.utils.forms.MoneyRowType;
import fr.fms.spring_proj.utils.forms.TextRowType;
import fr.fms.spring_proj.utils.table.DisplayTable;
import fr.fms.spring_proj.utils.InputUtils;
import fr.fms.spring_proj.utils.table.SearchTable;
import fr.fms.spring_proj.utils.StringUtils;
import org.antlr.v4.runtime.misc.ObjectEqualityComparator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

@Component
@Profile("tp")
public class TpShopRunner implements CommandLineRunner {
    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;
    public TpShopRunner(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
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
        List<Category> categories = categoryRepository.findAll();
        Map<Integer, String> listCategoryToMap = ListUtils.listCategoryToMap(categories);
        listCategoryToMap.put(0, "Aucune Category");
        Form createArticle = new Form(new TextRowType("Nom Article", "Veuillez entrez le nom de l'article"),
                new TextRowType("Marque", "Veuillez entrez la marque"),
                new MoneyRowType("Prix", "Veuillez entrez le prix"),
                new ListRowType("Category", "Veuillez entrez l'id de la catégorie", listCategoryToMap));
        Map<String, Object> resCreateArticle = createArticle.create(scanner);
        Integer idCategory = (Integer) resCreateArticle.get("Category");
        Category category = categoryRepository.findById(idCategory.longValue()).orElse(null);
        Article article = new Article((String) resCreateArticle.get("Nom Article"), (String) resCreateArticle.get("Marque"), (double) resCreateArticle.get("Prix"), category);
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
        List<Category> categories = categoryRepository.findAll();
        Map<Integer, String> listCategoryToMap = ListUtils.listCategoryToMap(categories);
        SearchTable<Article> searchTable = new SearchTable<>(articleRepository.findAll());
        String idArticle = searchTable.show(scanner, "Quel article souhaitez vous editez?" );
        if(idArticle!=null) {
            Article article = articleRepository.findById(Long.valueOf(idArticle)).orElse(null);
            if (article != null) {
                Form createArticle = new Form(new TextRowType("Nom Article", "Veuillez entrez le nom de l'article", article.getName()),
                        new TextRowType("Marque", "Veuillez entrez la marque", article.getBrand()),
                        new MoneyRowType("Prix", "Veuillez entrez le prix", article.getPrice()),
                        new ListRowType("Category", "Veuillez entrez l'id de la catégorie", article.getCategory().getId(),listCategoryToMap));
                Map<String, Object> resEdit = createArticle.edit(scanner);
                if(!resEdit.isEmpty()) {
                    for(Map.Entry<String, Object> modification : resEdit.entrySet()){
                        System.out.println(modification);
                        switch (modification.getKey()) {
                            case "Category":
                                Integer idCategory = (Integer) modification.getValue();
                                Category category = categoryRepository.findById(idCategory.longValue()).orElse(null);
                                article.setCategory(category);
                                break;
                            case "Prix":
                                double prix = (double)modification.getValue();
                                article.setPrice(prix);
                                break;
                            case "Marque":
                                String brand =  (String) modification.getValue();
                                article.setBrand(brand);
                                break;
                            case "Nom Article":
                                String nomArticle = (String) modification.getValue();
                                article.setName(nomArticle);
                                break;
                        }
                    }
                    System.out.println("Etes vous sur ? y/n");
                    if(InputUtils.readBoolean(scanner)) {
                        articleRepository.save(article);
                    }
                } else {
                    System.out.println("Aucune modification");
                }

            }
        }
    }

    public void ajouterUneCategorie(Scanner scanner) {
        Form categorieForm = new Form(new TextRowType("nom categorie", "Veuillez entrez le nom de la catégorie"));
        Map<String, Object> res = categorieForm.create(scanner);
        Category category = new Category();
        category.setName((String) res.get("nom categorie"));
        System.out.println(category);
        System.out.println("Etes vous sur ? y/n");
        if (InputUtils.readBoolean(scanner)) {
            categoryRepository.save(category);
        }
    }

    public void afficherUneCategorie() {
        List<Category> categories = categoryRepository.findAll();
        for(Category category: categories) {
            System.out.println(category);
        }
    }

    public void supprimerUneCategorie(Scanner scanner) {
        Form selectCategory = new Form(new ListRowType("CategoryId", "Veuillez entrez l'id de la category", ListUtils.listCategoryToMap(categoryRepository.findAll())));
        int idCategory = (int) selectCategory.create(scanner).get("CategoryId");
        Category categoryToDelete = categoryRepository.findById((long) idCategory).orElse(null);
        if (categoryToDelete != null) {
            System.out.println("Etes vous sur de vouloir Supprimer");
            if(InputUtils.readBoolean(scanner)) {
                categoryRepository.delete(categoryToDelete);
            }
        }
        else {
            System.out.println("Aucune suppression");
        }
    }

    public void modifierUneCategorie(Scanner scanner) {
        Form selectCategory = new Form(new ListRowType("CategoryId", "Veuillez entrez l'id de la category", ListUtils.listCategoryToMap(categoryRepository.findAll())));
        int idCategory = (int) selectCategory.create(scanner).get("CategoryId");
        Category categoryToEdit = categoryRepository.findById((long) idCategory).orElse(null);
        if (categoryToEdit != null) {
            Form editCategory = new Form(new TextRowType("CategoryName", "Quel nouveau nom ?",  categoryToEdit.getName()));
            String res = (String) editCategory.edit(scanner).get("CategoryName");
            categoryToEdit.setName(res);
            System.out.println(categoryToEdit);
            System.out.println("Etes vous sur ? y/n");
            if(InputUtils.readBoolean(scanner)) {
                categoryRepository.save(categoryToEdit);
            }
        }
        else {
            System.out.println("Aucune edition");
        }
    }

    public void afficherTousLesArticlesDuneCategorie(Scanner scanner) {
        Form selectCategory = new Form(new ListRowType("CategoryId", "Veuillez entrez l'id de la category", ListUtils.listCategoryToMap(categoryRepository.findAll())));
        int idCategory = (int) selectCategory.create(scanner).get("CategoryId");
        Category categoryActivitiesToDisplay = categoryRepository.findById((long) idCategory).orElse(null);
        if (categoryActivitiesToDisplay != null) {
            for (Article article : articleRepository.findByCategory(categoryActivitiesToDisplay)) {
                System.out.println(article);
            }
        }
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
                    ajouterUneCategorie(scanner);
                    break;
                case 8:
                    afficherUneCategorie();
                    break;
                case 9:
                    supprimerUneCategorie(scanner);
                    break;
                case 10:
                    modifierUneCategorie(scanner);
                    break;
                case 11:
                    afficherTousLesArticlesDuneCategorie(scanner);
                    break;
                case 12:
                    continueProgram = false;
                    break;

            }
        }
        scanner.close();
    }

}
