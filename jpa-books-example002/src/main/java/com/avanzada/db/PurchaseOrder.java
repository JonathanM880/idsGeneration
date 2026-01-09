package com.avanzada.db;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@ToString(exclude = {"lineItems","customer"})
@Entity
@Table(name = "purchaseorder")
public class PurchaseOrder {

    enum Status{
        NEW,
        PROCESSED,
        SHIPED,
        DELIVERED
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "deliveron")
    private LocalDateTime deliverOn;
    @Column(name = "placedon")
    private LocalDateTime placedOn;

    @Enumerated(EnumType.ORDINAL)
    private Status status;
    private Integer total;
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
    @OneToMany(mappedBy = "purchaseOrder")
    List<LineItem> lineItems;


}
