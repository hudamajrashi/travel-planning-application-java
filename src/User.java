package CodingLab10;
import java.util.Scanner;
public class User {
	private String username;
    private String password;
    private boolean loggedIn = false;
    public User(String username ,  String password) {
        this.username = username;
        this.password = password ;
    }

    public void register() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter password for " + username + ": ");
        this.password = scanner.nextLine();
        System.out.println("User " + username + " registered successfully.");
    }

    public void login(String enteredPassword) {
        if (this.password.equals(enteredPassword)) {
            loggedIn = true;
            System.out.println("Login successful. Welcome " + username + "!");
        } else {
            System.out.println("Incorrect password. Please try again.");
        }}
    public boolean isLoggedIn() {
        return loggedIn;}
    public String getUsername() {
        return username;
    }}


