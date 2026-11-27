import java.util.*;
class Stationary{
    private float pencil,pen,eraser,total;

    Stationary(){
        pencil = pen = eraser = 0.0f;
    }

    Stationary(float pencil, float pen, float eraser){
        this.pencil = pencil;
        this.pen = pen;
        this.eraser = eraser;
    }

    void initialiseValue(float pencil, float pen, float eraser){
      
        this.pencil = pencil;
        this.pen = pen;
        this.eraser = eraser;

    } 
    void initialiseValue(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Pen, pencil and Eraser value: ");
        pen = sc.nextFloat();
        pencil = sc.nextFloat();
        eraser = sc.nextFloat();
    }
    float GenerateBill(){
       total = pencil + pen + eraser;
       total = total + (total * 0.18f);

       return total;

    }

    void display(){
      System.out.println("Bill Amount = " + total);
    }

    public static void main(String[] args){
        Stationary s1  = new Stationary();
        s1.initialiseValue();
        float total = s1.GenerateBill();
        System.out.println("Total = " + total);
    }

    


}