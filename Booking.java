package kalai;
import java.util.List;


public class Booking {
private static int counter = 1000; private String bookingId; private int eventId;
private String buyer; private List<Seat> seats; private double amount; private String state;



public Booking(int eventId, String buyer, List<Seat> seats) { this.bookingId = "B" + (counter++);
this.eventId = eventId; this.buyer = buyer; this.seats = seats;
this.amount = computeAmount(); this.state = "Confirmed";
}
private double computeAmount() { double sum = 0;
for (Seat s : seats) {
sum += s.getPrice(); // use getter
}
return sum;
}


public String getBookingId() { return bookingId; } public int getEventId() { return eventId; }
public String getBuyer() { return buyer; } public double getAmount() { return amount; }
 
public String getState() { return state; } public List<Seat> getSeats() { return seats; }

public void cancel() { state = "Cancelled"; for (Seat s : seats) {
s.setStatus("Available"); // reset seats
}
}
public void printReceipt() { System.out.println(" Booking Receipt");
System.out.println("Booking ID: " + bookingId); System.out.println("Event ID : " + eventId); System.out.println("Buyer  : " + buyer); System.out.println("Seats  : " + seats.size()); System.out.println("Total Amt : " + amount); System.out.println("Status  : " + state); System.out.println("	");
}
}
