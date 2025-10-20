package com.example.lab500.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userName;
    private String courseName;

    @Column(length = 2000)
    private String commentary;

    private String phone;

    @Builder.Default
    private boolean handled = false;

    // === добавь это поле ===
    @ManyToMany
    @JoinTable(
            name = "request_operators",
            joinColumns = @JoinColumn(name = "request_id"),
            inverseJoinColumns = @JoinColumn(name = "operator_id")
    )
    @Builder.Default
    private Set<Operator> operators = new LinkedHashSet<>();
}
