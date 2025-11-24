package com.amitihiber.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

//import com.amitihiber.DAO.StudentDao;
import com.amitihiber.Entities.StudentDAO;

public class HibernateUtil {
	
	private static SessionFactory sessionFactory;
	
	static {
		try {
			sessionFactory=new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(StudentDAO.class).buildSessionFactory();
			
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static SessionFactory getSessionFactory()
	{
		return sessionFactory;
	}

}
