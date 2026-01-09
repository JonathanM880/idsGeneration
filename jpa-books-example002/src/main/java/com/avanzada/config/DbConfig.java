package com.avanzada.config;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

@ApplicationScoped
public class DbConfig {

    private EntityManagerFactory emf;

    @ApplicationScoped
    @Produces
    public EntityManager entityManager() {
        if (emf == null || !emf.isOpen()) {
            emf = Persistence.createEntityManagerFactory("avanzada");
        }
        return emf.createEntityManager();
    }
}
