package com.zoretaCreate.Product_Stock_API.model;

import com.zoretaCreate.Product_Stock_API.enums.ProductCategory;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "produtos")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    /* a anotação Column é usada para criar uma regra específica sobre a coluna.
        ex.: (nullable = false) não podendo deixar a coluna vazia.
        o próprio JPA já cria colunas para esses campos
        assim não precisamos colocar a anotação,
        mas caso temos uma regra sobre uma coluna em específico
        colocamos a anotação e em seguida a regra.
        */
    @Column(nullable = false)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ProductCategory category;

    @Column(nullable = false)
    private Boolean active = true;

    /*updatable serve para atualizar a coluna depois que criada,
    se for igual a false não pode alterar.*/
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

}
