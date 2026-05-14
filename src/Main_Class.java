package CodingLab10;
import java.util.*;
import java.util.Scanner;
public class Main_Class {
	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter your username: ");
	        String username = scanner.nextLine();

	        System.out.print("Create a password: ");
	        String password = scanner.nextLine();

	        User user = new User(username, password);

	        System.out.println("\nPlease login:");
	        System.out.print("Enter your password: ");
	        String loginPassword = scanner.nextLine();

	        user.login(loginPassword);

	        if (!user.isLoggedIn()) {
	            System.out.println("Login failed");
	            return;
	        }
	        TravelAgency agency = new TravelAgency("World Bridge Travel & Tourism");
	        System.out.println("\nWelcome to " + agency.getName() + "!");
	        agency.addFlight(new Flight("F101", "Riyadh", 15));
	        agency.addFlight(new Flight("F202", "Dammam", 80));
	        agency.addFlight(new Flight("F303", "Jeddah", 50));

	        agency.addHotel(new Hotel("Riyadh Hilton", "Riyadh", 2));
	        agency.addHotel(new Hotel("Radisson Hotel & Apartments", "Dammam", 3));
	        agency.addHotel(new Hotel("Jeddah Sheraton Hotel", "Jeddah", 1));


	        List<Destination> destinations = Arrays.asList(
	            new Destination("Riyadh", "Saudi Arabia", "Capital of the Kingdom of Saudi Arabia"),
	            new Destination("Dammam", "Saudi Arabia", "Coastal city known for innovation and industry"),
	            new Destination("Jeddah", "Saudi Arabia", "Gateway to Makkah and Red Sea charm")
	        );

	        System.out.print("\nSearch for destination: ");
	        String keyword = scanner.nextLine().toLowerCase();

	        boolean found = false;
	        for (Destination d : destinations) {
	            if (d.matches(keyword)) {
	                System.out.println(d);
	                found = true;
	            }}

	        if (!found) {
	            System.out.println("No destination matched your search.");
	        }
	        FlightBooking flightBooking = new FlightBooking(agency);
	        HotelBooking hotelBooking = new HotelBooking(agency);

	        System.out.println("\nAvailable Flights:");
	        flightBooking.showAvailableFlights();
	        System.out.print("Enter Flight ID to book: ");
	        String flightId = scanner.nextLine();
	        flightBooking.bookFlight(flightId, user.getUsername());

	       
	        System.out.println("\nAvailable Hotels:");
	        hotelBooking.showAvailableHotels();
	        System.out.print("Enter city name to book hotel: ");
	        String city = scanner.nextLine();
	        hotelBooking.bookHotel(city, user.getUsername());

	       
	    }
}
