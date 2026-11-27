import java.util.*;
class Plant {

    String name;
    double moistureLevel;

    Plant(String a, double ml){
        name = a;
        moistureLevel = ml;

    }

    void moistureCheck(){
        if(moistureLevel < 30)
        System.out.println("Watering [" + name+"]");
        else 
        System.out.println("Moisture Sufficient for [" + name + "]");
    }


}


class as21 {
    public static void main(String args[]){
        Plant pArr[] = new Plant[5];
        String arr[] = { "SoyaBean" , "Cotton", "MoneyPlant" , "rice" , "wheat"};
        int value = 28;
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<5;i++){
            System.out.println("Enter the Name of plant " + (i+1 )+"th and its moisture Level");
            String s = sc.nextLine();
            int ml = sc.nextInt();
            sc.nextLine();
            pArr[i] = new Plant(s,ml);

        }
        for(int i=0;i<5;i++){
            pArr[i].moistureCheck();
        }
    }
}