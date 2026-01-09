package com.avanzada.db;

import jakarta.persistence.*;
import lombok.*;

@ToString(exclude = {"book"})
@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "inventory")
public class Inventory {

    @Id
    private String bookIsbn;

    @OneToOne
    @MapsId
    @JoinColumn(name = "book_isbn")
    private Book book;

    private Integer sold;
    private Integer supplied;

    private Integer version;
}