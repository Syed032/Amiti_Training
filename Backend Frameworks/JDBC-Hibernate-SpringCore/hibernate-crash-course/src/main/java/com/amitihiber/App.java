package com.amitihiber;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.amitihiber.entities.Student;
import com.amitihiber.util.HibernateUtil;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        Student s1=new Student();
        s1.setName("Syed Rehman");
        s1.setCollege("ICEAS");
        s1.setActive(true);
        s1.setPhone("7899445676");
        s1.setFatherName("Syed Irshad");
        s1.setAbout("This is topper student");
        
        SessionFactory sessionFactory=HibernateUtil.getSessionFactory();
        Session session=sessionFactory.openSession();
        Transaction transaction=null;
        
        try {
        	
        	transaction=session.beginTransaction();
//            session.persist(s1);
            transaction.commit();
            System.out.println("student saved successfully..");
            
        }catch(Exception e)
        {
        	if(transaction!=null)
        	{
        		transaction.rollback();
        	}
        	e.printStackTrace();
        }
        finally {
        	session.close();
        }
        
        
    }
}
