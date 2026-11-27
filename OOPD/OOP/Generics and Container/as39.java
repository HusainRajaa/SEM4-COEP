import java.io.IOException;

class FlightBookingSystem {
    private int availableSeats = 5;

    public void searchFlight(String flightId) throws Exception {
        if (!flightId.equals("FL123") && !flightId.equals("FL456")) {
            throw new Exception("Invalid flight details: Flight " + flightId + " not found");
        }
        System.out.println("Flight:" + flightId + "is available.");
    }

    public synchronized void bookTicket(int requestedSeats) throws Exception {
        System.out.println(Thread.currentThread().getName() + "is attempting to book" + requestedSeats + " seats");
        if (requestedSeats <= 0) {
            throw new Exception("Invalid seat quantity.");
        }
        if (requestedSeats <= availableSeats) {
            Thread.sleep(500); 
            availableSeats -= requestedSeats;
            System.out.println("Booking successful! Seats remaining: " + availableSeats);
        } else {
            System.out.println("Booking failed. Not enough seats available.");
        }
    }

    public void checkSeats() {
        System.out.println("Current available seats: " + availableSeats);
    }

    public void calculateCost(int totalAmount, int seats) {
        try {
            int costPerSeat = totalAmount / seats;
            System.out.println("Calculated cost per seat: " + costPerSeat);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero while calculating cost per seat.");
        }
    }

    public void loadFlightData() throws IOException {
        throw new IOException("Input-output error: Failed to read flight data from file.");
    }
}

public class as39 {
    public static void main(String[] args) {
        FlightBookingSystem system = new FlightBookingSystem();

        Runnable bookingTask = new Runnable() {
            public void run() {
                try {
                    String thread1 = Thread.currentThread().getName();
                    
                    system.searchFlight("FL123");
                    
                    system.bookTicket(2);
                    
                    system.checkSeats();
                    
                    if (thread1.equals("User-2")) {
                        system.calculateCost(1000, 0);
                    }
                     else
                     {
                        system.calculateCost(1000, 2);
                    }
                    
                    system.loadFlightData();

                } catch (IOException e) {
                    System.out.println("IO Exception handled: " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("Exception handled: " + e.getMessage());
                }
            }
        };

        Thread user1 = new Thread(bookingTask, "User-1");
        Thread user2 = new Thread(bookingTask, "User-2");

        user1.start();
        user2.start();
    }
}