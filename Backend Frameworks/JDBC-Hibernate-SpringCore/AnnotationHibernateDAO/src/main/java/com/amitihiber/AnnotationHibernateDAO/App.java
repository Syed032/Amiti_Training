package com.amitihiber.AnnotationHibernateDAO;

import com.amitihiber.service.StudentService;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        StudentService service = new StudentService();

        service.addStudent("Syed", "Hyderabad");
        service.addStudent("Rehman", "Delhi");
        service.addStudent("Neha", "Mumbai");

        System.out.println("All Students:");
        service.showAllStudents();

        System.out.println("Updating Student city...");
        service.updateCity(1, "Bangalore");

        System.out.println("Deleting student with ID=3");
        service.removeStudent(3);

        System.out.println("Final Student List:");
        service.showAllStudents();
    }
}
