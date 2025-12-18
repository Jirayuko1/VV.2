package midterm;

import java.util.Scanner;

public class Carnivore extends Animal {
private boolean isHungry;

public Carnivore(String name,int age,String species,boolean isHungry){
super(name,age,species);
this.isHungry = isHungry;
}

public void hunt(){
    if (isHungry) {
    System.out.println("The animal is hunting.");   
    }else{
    System.out.println("The animal is not hungry.");  
    }
    
}
@Override
public void makeSound(){
System.out.println("Animal make a sound Roar!!");
}
   
    }
    


