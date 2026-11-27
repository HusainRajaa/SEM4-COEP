import java.util.*;

// Create a menu-driven program to calculate the area of different shapes:
// a. Circle (Input: radius)
// b. Rectangle (Input: length and breadth)
// c. Triangle (Input: base and height)
// 12. Use a switch case to handle the menu.
// 1. Write a program to find the sum of the digits of a number using a while loop.
// Example: Input: 1234
// Output: 10 (1 + 2 + 3 + 4)

class Assignment12 {
    double Area(double radius){
        return ((22/7) * 2 * radius);
    }
    double Area(double base, double height){
        return (0.5 * base * height);
    }
    double Area(int length, int breadth){
        return (length * breadth);
    }

    public static void main(String args[]){
        Assignment12 as = new Assignment12();
        System.out.println("Enter the Area you wanna find out A.Circle, B.Rectangle, C.Triangle");
        char a;
        Scanner sc = new Scanner(System.in);
        a = sc.next().charAt(0);
        if(a == 'A'){
            System.out.println("Enter radius");
            double rad = sc.nextDouble();
            System.out.println(as.Area(rad));
        }
        if(a == 'B'){
            System.out.println("Enter length and breadth");
            int rad = sc.nextInt();
            int rad2 = sc.nextInt();
            System.out.println(as.Area(rad,rad2));
        }
        if(a == 'C'){
            System.out.println("Enter base and height");
            double rad = sc.nextDouble();
            double rad2 = sc.nextDouble();
            System.out.println(as.Area(rad,rad2));
        }


        
    }
}