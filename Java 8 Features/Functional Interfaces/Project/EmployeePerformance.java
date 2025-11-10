package Project;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class EmployeePerformance {
    public static void main(String[] args) {
        
        Supplier<List<Employee>> empSup=()->Arrays.asList(
            new Employee("Syed", 35000.0, 4.4),
            new Employee("Abdul", 23000.0, 4.9),
            new Employee("Rehman", 40000.0, 4.4),
            new Employee("Manzoor", 55000.0, 3.2),
            new Employee("Neha", 50000.0, 4.4)
        );

        List<Employee> employees=empSup.get();

        Predicate<Employee> isEligibleBonus=(emp)->emp.rating>=4.0;

        Function<Employee,Double> calculateBonus=(emp)->emp.sal*0.10;

        Consumer<Employee> display=(emp)->System.out.println("Name : "+emp.name+" "+"Salary : "+emp.sal+" "+"Ratings : "+emp.rating);

        BiFunction<Double,Double,Double> BonusSalary=(salary,bonus)->salary+bonus;

        BiPredicate<Double,Double> highPerformer=(salary,rating)->salary>=40000.0 && rating>=4.0;

        BiConsumer<String,Double> printFinalSal=(name,total)->System.out.println(name+" total amount after adding binus "+total);

        System.out.println("-----Employee Performance Report-----");

        for(Employee e:employees)
        {
            display.accept(e);

            if(isEligibleBonus.test(e))
            {
                double bonus=calculateBonus.apply(e);
                double total=BonusSalary.apply(e.sal, bonus);

                if(highPerformer.test(e.sal, e.rating))
                {
                    printFinalSal.accept(e.name,total);
                }
            }
            else{
                System.out.println("Not eligible for bonus");
            }
        }

    }
    
}
