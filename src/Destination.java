package CodingLab10;

public class Destination {
	private String city;
    private String country;
    private String description;

    public Destination(String city, String country, String description) {
        this.city = city;
        this.country = country;
        this.description = description;
    }

    public boolean matches(String keyword) {
        if (keyword == null) return false;
        keyword = keyword.toLowerCase();

        return (city != null && city.toLowerCase().contains(keyword)) ||
               (country != null && country.toLowerCase().contains(keyword)) ||
               (description != null && description.toLowerCase().contains(keyword));
    }

    @Override
    public String toString() {
        return city + ", " + country + " - " + description;
    }
    }

