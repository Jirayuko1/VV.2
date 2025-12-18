package finall;

import java.util.Scanner;

public class Cylinder extends Shape {
   private double radius;
    private double height;
    
    public  Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
      }

    @Override
    public void calculateValue() {
        double[] f = {radius, height};
        boolean zero = false;
        
        for (double ff : f ) {
            if (ff <= 0 && ff==radius) {
                radius = 0;
                zero = true;
            } else if(ff <= 0 && ff==height){
                height = 0;
                zero = true;
            }
        }
        if (zero = true){
                    System.out.println("Invalid dimensions");
                  
        } else{ 
        double area = Math.PI * (Math.pow(radius,2) ) * height;
        System.out.println("area : " + area);
                
            }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input radius :" );
        double a = input.nextDouble();
        
        System.out.print("Input height :" );
        double b = input.nextDouble();
        
        Cylinder SS = new Cylinder(a,b);
        SS.calculateValue();
    }
}

