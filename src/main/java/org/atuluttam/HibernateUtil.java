package org.atuluttam;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil
{
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory()
    {
        Configuration configObj = new Configuration();
        configObj.configure("hibernate.cfg.xml");
        return configObj.buildSessionFactory();
    }

    public  static SessionFactory getSessionFactory()
    {
        return sessionFactory;
    }

    public  static void shutdown()
    {
        sessionFactory.close();
    }

}