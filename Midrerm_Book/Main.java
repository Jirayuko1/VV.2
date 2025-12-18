package Midrerm_Book;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Title : ");
        String name = input.next();
        
        System.out.print("Author : ");
        String year = input.next();
        
        System.out.print("Year : ");
        int type = input.nextInt();
        
        System.out.print("Size : ");
        double size = input.nextDouble();
        
        System.out.print("Read : ");
        String read = input.next();
        
        EBook eb = new EBook (name,year,type,size,read);
        
        System.out.println("-------------------------------");
        eb.showInfo();
        eb.checkSize();
        eb.read();
        
    }
}
