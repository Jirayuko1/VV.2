package Animal;

import java.util.Scanner;

public class ZooApp {
            public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Carnivore[] carnivores = new Carnivore[1];

        for (int i = 0; i < carnivores.length; i++) {
            System.out.print("Input name: ");
            String name = input.nextLine();

            System.out.print("Input age: ");
            int age = input.nextInt();


            System.out.print("Input species: ");
            String species = input.nextLine();

            System.out.print("Is Hungry (true/false): ");
            boolean hun = input.nextBoolean();

            carnivores[i] = new Carnivore(name, age, species, hun);
        }

        for (Carnivore carni : carnivores) {
            carni.showinfo();
            carni.hunt();
            if(carni.getage()<3){
                System.out.println("555");
            }else{
                System.out.println("6666");
            }}
    }
}