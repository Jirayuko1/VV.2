package interfacee;

public class Bicycle extends Vehicle implements Movable {

    public Bicycle(String brand, int year) {
        super(brand, year);
    }

    @Override
    public void move() {
        System.out.println("Moving by pedaling.");
    }

    @Override
    public void stop() {
        System.out.println("Stopping using hand brakes.");
    }

    @Override
    public void fuelType() {
        System.out.println("Fuel Type: Human Power");
    }
}
