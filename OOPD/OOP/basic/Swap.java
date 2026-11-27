import java.util.*;
class Swap {
    private int a, b;
    
    Swap(){
        this.a = 10;
        this.b = 20;
    }
    
    Swap(int a, int b){
          this.a = a;
          this.b = b;
    }
    Swap(Swap s){
        this.a = s.a;
        this.b = s.b;
    }
    void initialiseValue(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the values of A and B");
        this.a = sc.nextInt();
        this.b = sc.nextInt();
    }

    void swap(){
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
    }
    void display(){
        System.out.println("A = " + a + "\nB = " + b);

    }
    public static void main(String[] args){
        Swap s1 = new Swap();
        Swap s2 = new Swap(100,200);
        Swap s3 = new Swap(s2);
        s1.swap();
        s2.swap();
        s3.swap();
        s1.display();
        s2.display();
        s3.display();

    }
}