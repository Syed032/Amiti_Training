package com.amitihiber.DAO;

import java.util.List;

import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.amitihiber.Entities.StudentDAO;
import com.amitihiber.util.HibernateUtil;

public class StudentDao {
	
	public void saveStudent(StudentDAO student)
	{
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction t1=session.beginTransaction();
		session.persist(student);
		t1.commit();
		session.close();
		System.out.println("Data saved successfully....");
	}
	
	public StudentDAO getStudent(int id)
	{
		Session session=HibernateUtil.getSessionFactory().openSession();
		StudentDAO student=session.get(StudentDAO.class, id);
		session.close();
		return student;
	}
	
	public List<StudentDAO> getAllStudent()
	{
		Session session=HibernateUtil.getSessionFactory().openSession();
		List<StudentDAO> list=session.createQuery("from StudentDAO",StudentDAO.class).list();
		session.close();
		return list;
		
	}
	
	public void updateStudent(StudentDAO student)
	{
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction t2=session.beginTransaction();
		session.merge(student);
		t2.commit();
		session.close();
		System.out.println("Student updated");
		
	}
	
	
	public void deleteStudent(int id)
	{
		Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction t3 = session.beginTransaction();
        StudentDAO s = session.get(StudentDAO.class, id);
        if (s != null) 
        	session.remove(s);
        t3.commit();
        session.close();
        System.out.println("Student deleted: ID=" + id);
	}

	

}
