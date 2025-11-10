package DefualtMethods;

public class Bike implements Vehical{

    @Override
    public void start() {
        System.out.println("Bike has started.....");
    }

    @Override
    public void fuelType()
    {
        System.out.println("Fuel type is Electric");
    }

    public static void main(String[] args) {
        Vehical v=new Bike();
        v.start();
        v.fuelType();
    }

    
}