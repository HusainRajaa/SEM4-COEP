// 5. Write a program that calculates and displays the grade for n students based on
// their marks in five subjects. Input: Student name, marks for 5 subjects.
// i. ii. Calculate the total and average marks.
// Use conditional statements to assign grades:
// A for average >= 90
// B for average >= 75 and < 90
// C for average >= 50 and < 75
// F for average < 50
// Store the data in arrays and display the results.

import java.util.*;

class Student{

    private String name;
    private double[] marks;
    private double total;
    private double average;
    private char grade;

    void inputStudentData(){
        marks = new double[5];
        System.out.println("Enter Student Name and Subject Marks :");
        Scanner sc = new Scanner(System.in);
        this.name = sc.nextLine();
        for(int i=0;i<5;i++){
          
            marks[i] = sc.nextDouble();
            total += marks[i];
        }
        average = total/5.0;
        if(average >= 90)
            grade = 'A';
        else if(average >= 75 && average < 90)
            grade = 'B';
        else if(average >= 50 && average < 75)
            grade = 'C';
        else if(average < 50)
            grade = 'F';
        
    }
    void displayData(){
        System.out.println("Student Name = "  + this.name + " Total Marks = " + total + " Average = "+average);
        System.out.println("Grade = " + grade);
        
    }
    public static void main(String args[]){
        Student s1 = new Student();
        
        s1.inputStudentData();
        s1.displayData();

    }

    
}
