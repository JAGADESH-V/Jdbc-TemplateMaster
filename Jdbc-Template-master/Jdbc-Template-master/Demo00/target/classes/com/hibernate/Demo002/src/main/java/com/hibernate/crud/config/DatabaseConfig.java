package com.hibernate.crud.config;

import com.hibernate.crud.entity.Owner;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.service.ServiceRegistry;

import javax.security.auth.login.Configuration;

public class DatabaseConfig {

    public static SessionFactory getSessionFActory() {
        Configuration configuration = new Configuration().addAnnotatedClass(Owner.class);

        ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                .applySettings(configuration.getProperties())
                .build();

        return configuration.buildSessionFactory(serviceRegistry);

    }
}
