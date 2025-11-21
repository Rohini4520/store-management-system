package com.fullstackintern.store.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ratings", uniqueConstraints = @UniqueConstraint(columnNames = { "user_id", "store_id" }))
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Rating {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    @JoinColumn(name="user_id")
    private User user;

    @ManyToOne(optional=false)
    @JoinColumn(name="store_id")
    private Store store;

    @Column(nullable=false)
    private Integer rating;
}
