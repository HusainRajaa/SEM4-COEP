import java.util.*;

public class as2223 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Readings = 0;
        double temp;

        System.out.println(" Greenhouse Temperature Control System ");

        do {
            System.out.print("Enter current temperature (°C): ");
            temp = sc.nextDouble();

            if (temp < 18) {
                System.out.println("Action: Turn on HEATER.");
                Readings = 0; 
            } else if (temp > 28) {
                System.out.println("Action: Turn on COOLER.");
                Readings = 0; 
            } else {
                System.out.println("Action: Temperature is stable.");
                Readings++;
            }

            System.out.println("Stable count: " + Readings + "/3");
            
        } while (Readings < 3);

       
        sc.close();
    }
}