package interfacee;


public class Car extends Vehicle implements Movable {

    public Car(String brand, int year) {
        super(brand, year);
    }

    @Override
    public void move() {
        System.out.println("Moving by driving on the road.");
    }

    @Override
    public void stop() {
        System.out.println("Stopping using brake system.");
    }

    @Override
    public void fuelType() {
        System.out.println("Fuel Type: Gasoline");
    }
}