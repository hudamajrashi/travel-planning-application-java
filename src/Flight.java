package CodingLab10;
public class Flight {
	private String flightId;
    private String destination;
    private int availableSeats;
    public Flight(String flightId, String destination, int availableSeats) {
        this.flightId = flightId;
        this.destination = destination;
        this.availableSeats = availableSeats;
    }
    public boolean isAvailable() {
        return availableSeats > 0;
    }
    public void bookSeat() {
        if (availableSeats > 0) {
            availableSeats--;
        }
    }
    public String getFlightId() {
        return flightId;
    }
    public String getDestination() {
        return destination;
    }
    public int getAvailableSeats() {
        return availableSeats;
    }
    @Override
    public String toString() {
        return "[" + flightId + "] to " + destination + " - Seats available: " + availableSeats;
    }}
