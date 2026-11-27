 import java.util.*;

 class Car {
    private String make,model,color;
    private int year;

    Car(){
        make = model  = color = "xx";
        year = 2000;
    }
    Car(String make,String model,String color,int year){
     this.make = make;
     this.model = model;
     this.color = color;
     this.year = year;
    }

    Car(Car c){
     this.make = c.make;
     this.model = c.model;
     this.color = c.color;
     this.year = c.year;

    }
    void initialiseValue(){
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter Make, Model, Color and year of Car : ");
       make = sc.nextLine();
       model = sc.nextLine();
       color = sc.nextLine();
       year  = sc.nextInt();
    }

    void changeCarColor(String color){
     this.color = color;
    }

    void changeCarColor(){
     Scanner sc = new Scanner(System.in);
       System.out.println("Enter color of Car : ");
       String color = sc.nextLine();
       this.color = color;

       
    }

    void display(){
        System.out.println("Car Make = " + make + "Car Color = " + color + "Car Model = "+ model + "Car Manufacturing Year = " + year);

    }

}
class CarAssignment {
     public static void main(String args[]){
        Car car1 = new Car();
        car1.initialiseValue();
        car1.display();
        car1.changeCarColor();
        car1.display();
     }
}