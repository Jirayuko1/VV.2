package interfacee;

import java.util.Scanner;

public class SD {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Car car = new Car("Toyota", 2020);
        Bicycle bicycle = new Bicycle("Giant", 2018);

        System.out.println("--- Car ---");
        car.showInfo();
        car.move();
        car.stop();
        car.fuelType();

        System.out.println();

        System.out.println("--- Bicycle ---");
        bicycle.showInfo();
        bicycle.move();
        bicycle.stop();
        bicycle.fuelType();
    }
}

//public class SD {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//
//        System.out.print("Input Car Brand: ");
//        String carBrand = input.next();
//        System.out.print("Input Car Year: ");
//        int carYear = input.nextInt();
//
//        System.out.print("Input Bicycle Brand: ");
//        String bikeBrand = input.next();
//        System.out.print("Input Bicycle Year: ");
//        int bikeYear = input.nextInt();
//
//        Car car = new Car(carBrand, carYear);
//        Bicycle bicycle = new Bicycle(bikeBrand, bikeYear);
//
//        System.out.println("--- Car ---");
//        car.showInfo();
//        car.move();
//        car.stop();
//        car.fuelType();
//
//        System.out.println("--- Bicycle ---");
//        bicycle.showInfo();
//        bicycle.move();
//        bicycle.stop();
//        bicycle.fuelType();
//
//    }
//}