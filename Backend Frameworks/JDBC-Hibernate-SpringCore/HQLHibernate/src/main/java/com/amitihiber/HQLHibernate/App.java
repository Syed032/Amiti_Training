package com.amitihiber.HQLHibernate;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.amitihiber.entity.StudentHQL;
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
        Transaction ts=session.beginTransaction();
        
        //-------------------------------CREATE--------------------------------------------
        StudentHQL s1=new StudentHQL();
        s1.setName("Syed");
        s1.setCity("aaaa");
        StudentHQL s2=new StudentHQL();
        s2.setName("abdul");
        s2.setCity("bbbb");
        StudentHQL s3=new StudentHQL();
        s3.setName("rehman");
        s3.setCity("cccc");
//        session.persist(s1);
//        session.persist(s2);
//        session.persist(s3);
        ts.commit();
//        session.close();
        System.out.println("Data inserted successfully...");
        
        //-----------------------------READ--------------------------------------------------
        String hql="from StudentHQL";
        Query<StudentHQL> query=session.createQuery(hql,StudentHQL.class);
        List<StudentHQL> students=query.list();
        
        for(StudentHQL s:students)
        {
        	System.out.println(s.getId()+" "+s.getName()+" "+s.getCity());
        }
        
//        session.close();
        
        //--------------------------SELECT with WHERE condition-----------------------------------------------------
        String hql2="from StudentHQL where name=:name";
        Query<StudentHQL> query2=session.createQuery(hql2,StudentHQL.class);
        query2.setParameter("name","syed");
        StudentHQL x=query2.uniqueResult();
        System.out.println("Student found: " + x.getName());
        
        
        //--------------------------UPDATE using HQL-----------------------------------------------
        
        Transaction tx = session.beginTransaction();
        String hql3="update StudentHQL set name=:newName where id=:id";
        MutationQuery query3=session.createMutationQuery(hql3);
        query3.setParameter("newName", "Irshad");
        query3.setParameter("id", 2);
        int row=query3.executeUpdate();
        tx.commit();
        System.out.println(row+" updated successfully..");
        
        
        //-------------------------DELETE using HQL------------------------------------------------
        
        Transaction ty=session.beginTransaction();
        String hql4="delete from StudentHQL where id=:id";
        MutationQuery query4=session.createMutationQuery(hql4);
        query4.setParameter("id", 3);
        int rows=query4.executeUpdate();
        ty.commit();
        System.out.println(rows+"row deleted successfully...");
        
        
        
        		
        
        
    }
}
