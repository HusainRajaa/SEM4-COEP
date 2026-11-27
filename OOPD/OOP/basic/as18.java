// Employee Management System:Write a Java program to create a class named
// Employee that:
// a. Contains instance variables for name (String), age (int), salary (double),
// and a static variable companyName (String).
// b. has constructor to initialize the instance variables and a method to
// calculate the yearly salary.
// c. d. Includes a static method to set the companyName for all employees.
// Demonstrates the use of this keyword to access instance variables and
// differentiate them from method parameters.
// e. In the main() method, create objects of the Employee class, set their
// details, and print the yearly salary and other information.

import java.util.*;
class Employee {
    private String name;
    private int age;
    private double salary;

    private static String companyName = "COEP";


    Employee(String name, int age, double salary) {

        
        this.name = name;
        this.age = age;
        this.salary = salary;

    }
    
    double Calculate(){
        return (salary * 12);
    }

    static void setCompany(String name) { 
        companyName = name;
    }

    void display(){
        System.out.println("\n\nName = " + name + "\nAge = " + age + "\nYearly Salary = " + Calculate() + "\n\n" + "company Name : " + companyName); 
    }

    
}
class as18 {
    public static void main(String args[]){
        System.out.println("Enter Name, Age and salary : ");
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        int age = sc.nextInt();
        Double Salary = sc.nextDouble();
        Employee ee = new Employee(a, age ,Salary);
        Employee e2 = new Employee("Aman", 24 , 240000.0);
        Employee e3 = new Employee("Amit", 23 , 210000.0);

        Employee.setCompany("COEP");
        ee.display();
        e2.display();
        e3.display();

    }
}