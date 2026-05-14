package CodingLab10;

public class Hotel {
	 private String name;
	    private String city;
	    private int availableRooms;
	    public Hotel(String name, String city, int availableRooms) {
	        this.name = name;
	        this.city = city;
	        this.availableRooms = availableRooms;
	    }
	    public boolean isAvailable() {
	        return availableRooms > 0;
	    }
	    public void bookRoom() {
	        if (availableRooms > 0) {
	            availableRooms--;
	        }  }
          public String getCity() {
	        return city;
	    }
	    public String getName() {
	        return name;
	    }

	    @Override
	    public String toString() {
	        return "" + name + " - " + city + " | Rooms available: " + availableRooms;
	    }
}
