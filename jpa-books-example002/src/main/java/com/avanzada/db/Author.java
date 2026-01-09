package com.avanzada.db;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString(exclude = {"books"})
@Entity
@NoArgsConstructor
@Table(name = "author")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "author_seq")
    @SequenceGenerator(
            name = "author_seq",
            sequenceName = "author_id_seq",
            allocationSize = 50
    )
    private Long id;

    @Column(length = 50, nullable = false)
    private String name;

    @Version
    private Integer version;

    @ManyToMany(mappedBy = "authors")
    private List<Book> books;
}
