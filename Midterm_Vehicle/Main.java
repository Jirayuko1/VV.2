package Midterm_Vehicle;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Name : ");
        String name = input.next();
        
        System.out.print("Year : ");
        int year = input.nextInt();
        
        System.out.print("Type : ");
        String type = input.next();
        
        System.out.print("BatteryLevel : ");
        int b_Level = input.nextInt();
        
        System.out.print("Engine_Name : ");
        String e_name = input.next();
        
       
        ElectricVehicle ve = new ElectricVehicle (name,year,type,b_Level,e_name);
        
        System.out.println("----------------------------------");
        ve.showInfo();
        ve.checkBattery(b_Level);
        ve.startEngine();
    }
}
