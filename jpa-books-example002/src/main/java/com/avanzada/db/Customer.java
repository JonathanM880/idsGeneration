package com.avanzada.db;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString(exclude = {"purchaseOrders"})
@Entity
@Table(name = "customer", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"email", "name"})
})
public class Customer {
    @Id
    @SequenceGenerator(
            name = "seqcustomer",
            sequenceName = "seq_customer",
            allocationSize = 1000,
            initialValue = 10000
    )
    @GeneratedValue(generator = "seqcustomer")
    private Long id;
    private String email;
    private String name;
    private Integer version;

    @OneToMany(mappedBy = "customer")
    private List<PurchaseOrder> purchaseOrders;



}
