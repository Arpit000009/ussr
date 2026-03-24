package com.pro.util;



import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.pro.model.User;

public class HibernateUtil {
	
	private static SessionFactory sessionFactory;

    static {
        sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(User.class)
                .buildSessionFactory();
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
