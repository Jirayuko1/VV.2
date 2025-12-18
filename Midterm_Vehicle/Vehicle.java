package Midterm_Vehicle;
public class Vehicle {
    private String name;
    private int year;
    private String type;
    
    public Vehicle(String name,int year,String type){
        this.name=name;
        this.year=year;
        this.type=type;
    }
    
   public void startEngine(){
       System.out.println("Engine is starting...");
   }   
   public void showInfo(){
       System.out.println("Name : " + name);
       System.out.println("Year : " + year);
       System.out.println("Type : " + type);
   }
}
