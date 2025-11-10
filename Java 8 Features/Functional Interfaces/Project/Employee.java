package Project;

public class Employee {
    String name;
    Double sal;
    Double rating;

    public Employee(String name, Double sal, Double rating) {
        this.name = name;
        this.sal = sal;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Employee [name=" + name + ", sal=" + sal + ", rating=" + rating + "]";
    } 


    
}