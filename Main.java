import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static Scanner input = new Scanner(System.in);
    public static ArrayList<User> users = new ArrayList<>();
    public static ArrayList<Schedule> schedules = new ArrayList<>();
    public static ReservationManager manager = new ReservationManager();

    public static void main(String[] args) {
        users.add(new Administrator("A001", "Admin", "admin", "admin123"));

        for (int i = 1; i <= 3; i++) {
            LocalDate date = LocalDate.now().plusDays(i);
            schedules.add(new Schedule("S" + i, date, "09:00 AM"));
            schedules.add(new Schedule("S" + (i + 3), date, "01:00 PM"));
            schedules.add(new Schedule("S" + (i + 6), date, "03:00 PM"));
        }

        while (true) {
            System.out.println("\n===== RESERVEEASE =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Project Information");
            System.out.println("4. Help");
            System.out.println("5. Exit");

            int choice = readInt("Choose: ");

            switch (choice) {
                case 1:
                    register();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    System.out.println("ReserveEase is a Java reservation management system.");
                    break;
                case 4:
                    System.out.println("Register an account or login to use the system.");
                    System.out.println("Admin account: admin / admin123");
                    break;
                case 5:
                    System.out.println("Thank you for using ReserveEase!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }

    public static String readText(String message) {
        System.out.print(message);
        return input.nextLine().trim();
    }

    public static void register() {
        System.out.println("\n--- CUSTOMER REGISTRATION ---");

        String name = readText("Full Name: ");
        String username = readText("Username: ");

        if (findUser(username) != null) {
            System.out.println("Username already exists.");
            return;
        }

        String password = readText("Password: ");
        String contact = readText("Contact Number: ");

        users.add(new Customer(
            "C" + (users.size()),
            name, username, password, contact
        ));

        System.out.println("Registration successful.");
    }

    public static User findUser(String username) {
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                return user;
            }
        }
        return null;
    }

    public static void login() {
        String username = readText("Username: ");
        String password = readText("Password: ");

        User user = findUser(username);

        if (user != null && user.login(password)) {
            System.out.println("Welcome, " + user.getFullName() + "!");
            user.displayMenu();
        } else {
            System.out.println("Incorrect username or password.");
        }
    }

    public static void showSchedules() {
        System.out.println("\n--- AVAILABLE SCHEDULES ---");

        for (Schedule s : schedules) {
            String status = manager.isAvailable(s) ? "Available" : "Booked";
            System.out.println(s.getId() + " | " + s.getDate()
                    + " | " + s.getTime() + " | " + status);
        }
    }

    public static Schedule findSchedule(String id) {
        for (Schedule s : schedules) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    public static void searchSchedule() {
        try {
            LocalDate date = LocalDate.parse(
                readText("Enter date (YYYY-MM-DD): ")
            );

            boolean found = false;

            for (Schedule s : schedules) {
                if (s.getDate().equals(date)) {
                    System.out.println(s.getId() + " | " + s.getTime()
                            + " | " + (manager.isAvailable(s) ? "Available" : "Booked"));
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No schedules found.");
            }
        } catch (Exception e) {
            System.out.println("Invalid date format.");
        }
    }
}
