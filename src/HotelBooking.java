package CodingLab10;

public class HotelBooking {
	private TravelAgency agency;

    public HotelBooking(TravelAgency agency) {
        this.agency = agency;
    }

    public void showAvailableHotels() {
        for (Hotel h : agency.getHotels()) {
            if (h.isAvailable()) {
                System.out.println(h);
            }
        }
    }

    public boolean bookHotel(String city, String username) {
        for (Hotel h : agency.getHotels()) {
            if (h.getCity().equalsIgnoreCase(city) && h.isAvailable()) {
                h.bookRoom();
                System.out.println("Hotel booked in " + city + " for " + username);
                return true;
            }
        }
        System.out.println("No available hotel in " + city);
        return false;
    }
}
