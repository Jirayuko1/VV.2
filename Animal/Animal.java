package Animal;
public class Animal {
    private String name;
    private int age;
    private String species;
    private String inheritance;
     private String pane;
    
    public Animal (String name,int age,String species){
    this.name = name;
    this.age=age;
    this.species=species;
    }
    public void makeSound(){
        System.out.println("Animal make a sound : ");
    }
         public void showinfo(){
             System.out.println("name : "+name);
             System.out.println("age : "+age);
             System.out.println("species : "+species);
    }
         public int getage(){
         
             return age;
         }
}
