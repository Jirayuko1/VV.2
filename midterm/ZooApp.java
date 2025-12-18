package midterm;
import java.util.Scanner;

public class ZooApp {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
        System.out.println("Enter information for animal : ");    
        
        System.out.print("Input name :");
        String name = input.nextLine();
        
        System.out.print("Input age :");
        int age = input.nextInt();
        
        System.out.print("Input species :");
        String species = input.nextLine();
        
        System.out.print("Input hungry :");
        boolean hun = input.nextBoolean();

        Carnivore carni = new Carnivore(name,age,species,hun);
        
        System.out.println("----------------------------");
        System.out.println("Animals in the zoo");
        carni.showInfo();
        carni.hunt();
        if (carni.getAge()<3) {
            System.out.println("This is a young animal");
        }else{
            System.out.println("This is an adult animal");
        }
           
        
    
    }
    
}
