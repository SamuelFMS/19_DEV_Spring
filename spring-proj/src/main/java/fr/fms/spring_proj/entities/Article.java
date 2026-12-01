package fr.fms.spring_proj.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity @Getter @Setter @ToString
public class Article {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String brand;
    private double price;

    @ManyToOne
    private Category category;

    public Article() {}

    public Article(String name, String brand, double price, Category category) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.category = category;
    }
}
