package AANN;
import java.util.Scanner;

public class ZooApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter information for animal : ");
        System.out.print("Input Name : ");
        String name = input.next();
        System.out.print("Input Age : ");
        int age = input.nextInt();
        System.out.print("Input Species : ");
        String species = input.next();
        System.out.print("Input Hungry : ");
        boolean isHungry = input.nextBoolean();
        
        Carnivore aa = new Carnivore(name,age,species,isHungry);
        System.out.println("---------------------------------------------");
        System.out.println("Animal in the zoo");
        aa.showInfo();
        aa.hunt();
        if(aa.getage()<3){
            System.out.println("This is a young animal");
        }else{
            System.out.println("This is an adult animal");
        }
    }
}
 