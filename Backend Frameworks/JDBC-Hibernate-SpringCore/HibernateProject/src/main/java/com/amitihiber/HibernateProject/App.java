package com.amitihiber.HibernateProject;

import org.hibernate.Session;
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
        
        Session session=HibernateUtil.getSessionFactory().openSession();
        Transaction transaction=session.beginTransaction();
        
//        --------------------------CREATE------------------------------------
        Student s1=new Student();
        s1.setId(101);
        s1.setName("Rehman");
        s1.setCity("Bangalore");
        
        Student s2=new Student();
        s2.setId(102);
        s2.setName("Abdul");
        s2.setCity("Kolar");
        
        Student s3=new Student();
        s3.setId(103);
        s3.setName("Syed");
        s3.setCity("KGF");
        
//        session.persist(s1);
//        session.persist(s2);
//        session.persist(s3);
        
        transaction.commit();

        System.out.println("Record insert successfully..");
        
        
//        ---------------------------READ----------------------------------------
        
        Student s=session.get(Student.class, 101);
        if(s!=null)
        {
        	System.out.println("Student Found");
        	System.out.println("Student id "+s.getId()+" "+"Student Name "+s.getName()+" "+"Student location "+s.getCity());	
        }
        else
        {
        	System.out.println("Sorry No Data Found...");
        }
        System.out.println("Data is Fetched successfully....");
        
        
        //------------------------UPDATE--------------------------------------------
        
        Transaction t1=session.beginTransaction();
        s2.setCity("aaaaaaa");
        session.merge(s2);
        t1.commit();
        System.out.println("Data updated successfully");
        
        //----------------------------DELETE--------------------------------------------
        
        Transaction t2=session.beginTransaction();
        session.remove(s3);
        t2.commit();
        System.out.println("Record deleted successfully...");
        
        
        
        session.close();
        
     
        
        
        
        
    
    }
}
