package com.vbs.demo.models;

import jakarta.persistence.*;
import lombok. AllArgsConstructor;
import lombok.Data;
import lombok. NoArgsConstructor;
import org.hibernate.cache.spi.entry.StructuredCacheEntry;
import org.springframework.boot.logging.logback.StructuredLogEncoder;

import javax.lang.model.util.Elements;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    @Column(nullable = false, unique = true)
    String username;
    @Column(nullable = false)
    String password;
    @Column(nullable = false, unique = true)
    String email;
    @Column(nullable = false, unique = true)
    String name;
    @Column(nullable = false)
    String role;
    @Column(nullable = false)
    double balance;

}

