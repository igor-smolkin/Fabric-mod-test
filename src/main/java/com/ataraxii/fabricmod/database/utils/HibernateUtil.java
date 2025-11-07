package com.ataraxii.fabricmod.database.utils;

import com.ataraxii.fabricmod.database.entity.Message;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public final class HibernateUtil {
    private static SessionFactory sessionFactory;

    static {
        try {
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Message.class)
                    .buildSessionFactory();

        } catch (Exception e) {
            throw new RuntimeException("Ошибка инициализации бд", e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}