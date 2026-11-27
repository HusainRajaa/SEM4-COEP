// 6. Write a program to check if a given year is a leap year.
// A year is a leap year if:
// It is divisible by 4, and
// It is not divisible by 100 unless it is also divisible by 400.
// Use conditional statements to check the conditions.

import java.util.*;

class Leap {
    private int year;
    Leap(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the year");
        this.year = sc.nextInt();
    }

    void checkAndDisplay(){
        if(year % 4 == 0 && ( (year % 100 != 0) || (year % 400 == 0) ))
        System.out.println("The year is a leap year");
        else
        System.out.println("The year is not a leap year");

    }
    public static void main(String[] args){
        Leap l1 = new Leap();
        l1.checkAndDisplay();



    }
}