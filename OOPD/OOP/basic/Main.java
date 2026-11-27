import java.util.*;


class assignment131 {
    private int int1;
    private byte byte1;
    private double double1;
    private float float1;
    private char char1;
    private boolean bool1;
    private short short1;
    private long long1;

    public  static int x = 0;

    void initialise(){
        int thisIsInstanceVar;
        Scanner sc = new Scanner(System.in);
       thisIsInstanceVar = sc.nextInt();

       int1 = sc.nextInt();
        byte1 = sc.nextByte();
        double1 = sc.nextDouble();
        float1 = sc.nextFloat();
        char1 = sc.next().charAt(0);
        bool1 = sc.nextBoolean();
        long1 = sc.nextLong();
         System.out.println( "Instance Var" + thisIsInstanceVar);

    }

    void display(){
        
        System.out.println("Int = " + int1 + " Byte = " + byte1 + " Double = " + double1 + " Float = "+ float1 + " Char = " + char1 + " Bool = " + bool1 + " Short = " + short1 + " Long = " + long1);
       
        System.out.println("X = "  + x);
    }

     
}

class Main  {
    public static void main(String args[]){
        assignment131 aa = new assignment131();

        aa.initialise();
        aa.display();
        assignment131.x = 278;
        System.out.println(assignment131.x);

    }
}