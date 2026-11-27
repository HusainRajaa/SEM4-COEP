class SensorReading {
    String zoneName;


    double temperature;

    double humidity;

    double pH;

   
    SensorReading(String zoneName, double temperature, double humidity, double pH) {
        this.zoneName = zoneName;
         this.temperature = temperature;
        this.humidity = humidity;
        this.pH = pH;
    }
}

public class as2425 {
    public static void main(String[] args) {
       
        SensorReading[] zones = new SensorReading[4];
        
         zones[0] = new SensorReading("Zone A ", 22.5, 65.0, 6.2);   
         zones[1] = new SensorReading("Zone B ", 15.0, 40.0, 5.0);
      zones[2] = new SensorReading("Zone C ", 30.0, 85.0, 7.5);   
        zones[3] = new SensorReading("Zone D ", 24.0, 70.0, 6.8);    

       
      
        for (SensorReading zone : zones) {
            boolean isAbnormal = false;
            String reason = "";

            
            if (zone.temperature < 18 || zone.temperature > 28) {
                isAbnormal = true;
                reason += "Temp: " + zone.temperature + "°C] ";
            }


           if (zone.humidity < 50 || zone.humidity > 80) {
                isAbnormal = true;
                reason += "Humidity: " + zone.humidity + "%] ";
            }

           
            if (zone.pH < 5.5 || zone.pH > 7.0) {
                isAbnormal = true;
                reason += "pH: " + zone.pH + "] ";
            }

            
            if (isAbnormal) {
               System.out.println("Zones requiring attentions : ");
                System.out.println("Abnormalities in  "+  zone.zoneName + reason);
                
            }
        }
    }
}