package CodingLab10;

public class FlightBooking {
	private TravelAgency agency;

    public FlightBooking(TravelAgency agency) {
        this.agency = agency;
    }

    public void showAvailableFlights() {
        for (Flight f : agency.getFlights()) {
            if (f.isAvailable()) {
                System.out.println(f);
            }
        }
    }

    public boolean bookFlight(String flightId, String username) {
        for (Flight f : agency.getFlights()) {
            if (f.getFlightId().equalsIgnoreCase(flightId) && f.isAvailable()) {
                f.bookSeat();
                System.out.println("Flight booked for " + username);
                return true;
            }
        }
        System.out.println("Flight not available.");
        return false;
    }
}
