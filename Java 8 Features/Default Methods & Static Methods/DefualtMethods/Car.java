package DefualtMethods;

public class Car implements Vehical{

    @Override
    public void start() {
        System.out.println("Car has started..");
    }

    public static void main(String[] args) {
        Car c=new Car();
        c.start();
        c.fuelType();
    }
    
}
