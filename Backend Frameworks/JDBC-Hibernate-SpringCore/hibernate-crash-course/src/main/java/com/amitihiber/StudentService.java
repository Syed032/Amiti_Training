package com.amitihiber;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.amitihiber.entities.Student;
import com.amitihiber.util.HibernateUtil;

public class StudentService {
	private SessionFactory sessionFactory=HibernateUtil.getSessionFactory();
	
	//save
	public void saveStudent(Student student)
	{
		try(Session session=sessionFactory.openSession())
		{
			Transaction beginTransaction=session.beginTransaction();
			session.persist(student);
			beginTransaction.commit();
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	//get by id
	
	public Student getById(long studentId)
	{
		try(Session session=sessionFactory.openSession()) 
		{
			Student student=session.get(Student.class, studentId);
			return student;
		}catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}
	
	// update
	
	public Student updateStudent(long studentId,Student student)
	{
		try (Session session=sessionFactory.openSession()){
			
			Transaction transaction=session.beginTransaction();
			
			Student oldStudent=session.get(Student.class, studentId);
			if(oldStudent != null)
			{
				oldStudent.setName(student.getName());
				oldStudent.setFatherName(student.getFatherName());
				
				oldStudent=session.merge(oldStudent);
			}
			transaction.commit();
			return oldStudent;
			
		}
	}
	
	//delete
	
	public void deleteStudent(long studentId)
	{
		try(Session session=sessionFactory.openSession()){
			Transaction transaction=session.beginTransaction();
			Student student=session.get(Student.class, studentId);
			if(student!=null)
			{
				session.remove(student);
			}
			transaction.commit();
		}
	}
	
	
	public List<Student> getAllStudentsHQL()
	{
		try(Session session=sessionFactory.openSession()) {
			String getHQL="from Student";
			Query<Student> query=session.createQuery(getHQL,Student.class);
			return query.list();	
		}
	}
	
	//get student by name
	
	public Student getStudentByNameHQL(String name)
	{
		try(Session session=sessionFactory.openSession()){
			String getByNameHql="from student where name=:studentName";
			Query<Student> query=session.createQuery(getByNameHql,Student.class);
			query.setParameter("studentName",name);
			return query.uniqueResult();
		}
		
	}

}
