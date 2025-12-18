package Animal;

public class Carnivore extends Animal {
    private boolean isHungry;

    public  Carnivore (String name,int age,String species,boolean isHungry){
    super(name,age,species);
    this.isHungry=isHungry;
    }
            
    public void hunt() {
        if (isHungry) {
            System.out.println("The animal is Hungry");
        } else {
            System.out.println("The animal is not Hungry");
        }
    }

    @Override
    public void makeSound() {
        System.out.println("Animal made a roar");
    }
}