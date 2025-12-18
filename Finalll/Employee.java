package Finalll;

import java.util.Scanner;

public class Employee implements EmployeeInfo {

    String name;
    String employee;
    double baseSalary;
    double bonus;
    double deduction;
    double netSalary;

    public String[] InputData() {
        String data[] = new String[5];
        String[] prompts = {
            "Input your name : ",
            "Input your employee : ",
            "Input your baseSalary : ",
            "Input your bonus : ",
            "Input your deduction : "
        };

        Scanner input = new Scanner(System.in);

        for (int i = 0; i < data.length; i++) {
            System.out.print(prompts[i]);
            data[i] = input.next();
        }
        return data;
    }

    public void setData(String data[]) {
        name = data[0];
        employee = data[1];
        baseSalary = Double.parseDouble(data[2]);
        bonus = Double.parseDouble(data[3]);
        deduction = Double.parseDouble(data[4]);
    }

    @Override
    public void calculateSalay() {
        boolean zero = false;
        if (baseSalary < 0 || deduction <= 0) {
            zero = true;
        }

        if (zero) {
            System.out.println("Invalid baseSalary or Deduction");
        } else {
            netSalary = baseSalary + bonus - deduction;
        }
    }

    @Override
    public void setSalary() {
        System.out.println("Net Salary set to : " + netSalary);
    }

    public static void main(String[] args) {

        Employee SSS = new Employee();
        String data[] = SSS.InputData();
        SSS.setData(data);
        SSS.calculateSalay();
        SSS.setSalary();

    }
}
