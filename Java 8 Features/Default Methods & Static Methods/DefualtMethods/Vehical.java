package DefualtMethods;

interface Vehical {
    void start();

    default void fuelType()
    {
        System.out.println("Fuel Type is Petrol");
    }
}