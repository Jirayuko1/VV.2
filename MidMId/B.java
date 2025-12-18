package MidMId;

import java.util.Scanner;

public class B {
    public double money(double a){
        return a;
    }

    public double money(double b, double c){
        return (b + c) / 2; 
    }

    public static void main(String[] args) {
        B bbb = new B();
        
        double result1 = bbb.money(10);
        System.out.println("Result1 = " + result1);

        double result2 = bbb.money(10, 20);
        System.out.println("Result2 = " + result2);
    }
}