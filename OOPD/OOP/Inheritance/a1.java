import java.util.*;

class A1 {
     protected int a = 10;
     void show(){
        System.out.println(a);

     }

}

class A2 extends A1 {

    private int b = 20;
    void show(){
        System.out.println(a + 1);
    }
}

class a1 {
    public static void main(String args[]){
        A1 aa = new A2();
        aa.show();
        aa = new A1();
        aa.show();

        A1 bb = new A1();
        bb.show();
    }
}