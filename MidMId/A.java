package MidMId;

import java.util.Scanner;

import java.util.Scanner;
import java.util.function.IntConsumer;

public class A {

    public void printTable(int n) {
        System.out.println(" * " + n + " normal:");
        for (int i = 1; i <= 12; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
        System.out.println();
    }

    public void printTableReverse(int n) {
        System.out.println(" * " + n + " (reverse):");
        for (int i = 12; i >= 1; i--) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
        System.out.println();
    }

    public void run(int aa) {
        IntConsumer methodToRun = (aa <= 6) ? 
        this::printTable : this::printTableReverse;
        methodToRun.accept(aa);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input > (1-12) :  ");
        int aa = input.nextInt();

        A obj = new A();
        obj.run(aa);
    }
}