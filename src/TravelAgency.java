package CodingLab10;
import java.util.ArrayList;
import java.util.List;
public class TravelAgency {
	private String name;
    private List<Flight> flights;
    private List<Hotel> hotels;

    public TravelAgency(String name) {
        this.name = name;
        this.flights = new ArrayList<>();
        this.hotels = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public void addHotel(Hotel hotel) {
        hotels.add(hotel);
    }
    public List<Flight> getFlights() {
        return flights; }
    public List<Hotel> getHotels() {
        return hotels;
    }}
