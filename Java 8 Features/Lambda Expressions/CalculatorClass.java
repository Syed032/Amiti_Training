import java.util.Scanner;

public class CalculatorClass {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the value of a : ");
        // int a=sc.nextInt();
        System.out.println("Enter the value of b : ");
        // int b=sc.nextInt();

        Calculator add=(a,b)->a+b;
        System.out.println("Addition : "+ add.calculate(sc.nextInt(), sc.nextInt()));

        Calculator sub=(a,b)->a-b;
        System.out.println("Subtraction : "+sub.calculate(sc.nextInt(),sc.nextInt()));

        Calculator mul=(a,b)->a*b;
        System.out.println("Multiplication : "+mul.calculate(sc.nextInt(),sc.nextInt()));

        Calculator div=(a,b)->{
            if(b==0)
            {
                System.out.println("cannot divide by zero");
                return 0;
            }
            return a/b;

        };
        System.out.println("Division : "+div.calculate(sc.nextInt(),sc.nextInt()));

        Calculator mod=(a,b)->a%b;
        System.out.println("Modulus : "+mod.calculate(sc.nextInt(),sc.nextInt()));
    }
    
}
