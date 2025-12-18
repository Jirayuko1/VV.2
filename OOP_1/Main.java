package OOP_1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        
        System.out.print("input width :");
        int a = input.nextInt();
        
        System.out.print("input height :");
         int b = input.nextInt();
        
        Rectangle  rg = new Rectangle (a,b);
       rg.calculateArea();
    }
}
