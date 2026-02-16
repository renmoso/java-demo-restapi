package com.example.demo_api.entity;
import jakarta.persistence.*;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")

public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private Integer quantity;

    //Constructors, getters, setters and other methods

    //Getters
    public Long getId() {
        return id;
    }   

    public String getName() {
        return name;
    }   

    public Double getPrice() {
        return price;
    }   

    public Integer getQuantity() {
        return quantity;
    }   

    //Setters
    public void setId(Long id) {
        this.id = id;       
    }

    public void setName(String name) {
        this.name = name;       
    }   

    public void setPrice(Double price) {
        this.price = price;       
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;       
    }

}
