package com.avanzada.db;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString(exclude = {"book", "purchaseOrder"})
@Entity
@Table(name = "lineitem")
public class LineItem {

    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "lineitem_gen")
    @TableGenerator(
            name = "lineitem_gen",
            table = "ids_generados_lineitem",
            pkColumnName = "nombre_tabla",
            valueColumnName = "ultimo_id",
            pkColumnValue = "LINEITEM",
            allocationSize = 1,
            initialValue = 1
    )
    @Column(name = "id")
    private Integer id;

    @Column(nullable = false)
    private Integer quantity;

    @ManyToOne(optional = false)
    @JoinColumn(name = "order_id")
    private PurchaseOrder purchaseOrder;

    @ManyToOne(optional = false)
    @JoinColumn(name = "book_isbn")
    private Book book;
}
