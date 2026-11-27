import java.util.*;
class MyThread extends Thread {
     private int counter;

     MyThread(){
        counter = 1;
     }

     public void run(){

        for(counter=1;counter<10;counter++){
             System.out.println(Thread.currentThread().getName() + " : " + counter );
        }
     }

}

class Main { 
    public static void main(String args[]){

        MyThread[] t = new MyThread[5];

        for(int i=0; i<5; i++)
        {
            t[i] = new MyThread();
            t[i].start();

        }


    }
}