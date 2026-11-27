// Write a program to calculate the area of a circle, rectangle, and triangle using
//appropriate data types
import java.util.*;

class as16 {
    double Area(double radius){
        return ( 3.14 * 2 * radius);
    }
    int Area(int len,int breadth){
        return (len * breadth);
    }

    double Area(double height, double base){
        return (0.5 * base * height);

    }


    public static void main(String args[]){
        as16 aa = new as16();
        System.out.println("triangle = " + aa.Area(12.32,34.00));
        System.out.println("Circle = " + aa.Area(23.23));
        System.out.println("REctangle = " + aa.Area(23,32));
    }

    

}