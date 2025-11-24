package com.amitihiber.service;

import java.util.List;

import com.amitihiber.DAO.StudentDao;
import com.amitihiber.Entities.StudentDAO;

public class StudentService {
	private StudentDao s=new StudentDao();
	
	public void addStudent(String name,String city)
	{
		StudentDAO s1=new StudentDAO();
		s1.setName(name);
		s1.setCity(city);
		s.saveStudent(s1);
	}
	
	public void showAllStudents()
	{
		List<StudentDAO> li=s.getAllStudent();
		li.forEach(System.out::println);
	}
	
	public void updateCity(int id,String newCity)
	{
		StudentDAO s2=s.getStudent(id);
		s2.setCity(newCity);
		s.updateStudent(s2);
	}
	
	public void removeStudent(int id)
	{
		s.deleteStudent(id);
	}

}
