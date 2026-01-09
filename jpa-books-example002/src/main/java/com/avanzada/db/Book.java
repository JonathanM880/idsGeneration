package com.avanzada.db;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@ToString(exclude = {"authors", "inventory","lineItem"})
@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "book")
public class Book {

    @Id
    private String isbn;
    private String title;
    private BigDecimal price;
    private Integer version;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "books_authors",
            joinColumns = @JoinColumn(name = "book_isbn"),
            inverseJoinColumns = @JoinColumn(name = "authors_id")
    )
    private List<Author> authors;
    @OneToOne(mappedBy = "book")
    private Inventory inventory;
    @OneToMany(mappedBy = "book" )
    List<LineItem> lineItem;
}



