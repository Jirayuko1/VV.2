package Midterm_Vehicle;
public class ElectricVehicle extends Vehicle {
    private int batteryLevel;
    private String Engine_Name;
    
    
public ElectricVehicle (String name,int year,String type,int batteryLevel,String Engine_Name){
    super(name,year,type);
    this.batteryLevel=batteryLevel;
    this.Engine_Name=Engine_Name;
                
    }
public void checkBattery(int battery){
    if(batteryLevel<20){
        System.out.println("Battery low. Please recharge.");
    }else{
        System.out.println("Battery level is sufficient.");
    }
}
    @Override
     public void startEngine(){
       System.out.println("Starting electric engine : " +Engine_Name);
   }   
}
    

