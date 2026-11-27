import java.util.*;

class MyThread extends Thread {
    public int x = 10;
    MyThread(){

    }
    MyThread(String name){
        super(name);
    }
    void x() throws Exception {
         System.out.println("hi");
    }
    public void run() {
        System.out.println("Thread is running");
        for(int i=0;i<10;i++){
            System.out.println("Thread Count = " + (i + x));
            x++;
              
           
        
        }
    }
}

class A {
    public static void main(String args[])  {
        
        MyThread t1 = new MyThread();
        
        t1.start();
        MyThread t2 = new Thread("husain");
        t2.start();
        System.out.println("thrad name  : " + t2.getName());
    
        System.out.println("Hiiiii");
       
    }
}