import java.util.*;
class MyThread extends Thread {
     private int counter;

     MyThread(){
        counter = 1;
     }
     void increment(){
        System.out.println("Thread = " + Thread.currentThread().getName() + " Counter Value " + counter );
        counter++;
     }
     public void run(){
        for(int i=0;i<10;i++){
            increment();
        }
     }

}

class Main { 
    public static void main(String args[]){

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        MyThread t3 = new MyThread();
        MyThread t4 = new MyThread();
        MyThread t5 = new MyThread();

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();


    }
}