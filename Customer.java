public class Customer extends User {
    private String customerId;
    private String contactNumber;

    public Customer(String customerId, String name,
                    String username, String password, String contactNumber) {
        super(customerId, name, username, password);
        this.customerId = customerId;
        this.contactNumber = contactNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    @Override
    public void displayMenu() {
        while (true) {
            System.out.println("\n===== CUSTOMER MENU =====");
            System.out.println("1. View Available Schedules");
            System.out.println("2. Search Schedule by Date");
            System.out.println("3. Make Reservation");
            System.out.println("4. View My Reservations");
            System.out.println("5. View Pending Reservations");
            System.out.println("6. Update Reservation");
            System.out.println("7. Cancel Reservation");
            System.out.println("8. View My Account");
            System.out.println("9. Logout");

            int choice = Main.readInt("Choose: ");

            switch (choice) {
                case 1:
                    Main.showSchedules();
                    break;
                case 2:
                    Main.searchSchedule();
                    break;
                case 3:
                    makeReservation();
                    break;
                case 4:
                    viewReservations("ALL");
                    break;
                case 5:
                    viewReservations("PENDING");
                    break;
                case 6:
                    updateReservation();
                    break;
                case 7:
                    cancelReservation();
                    break;
                case 8:
                    System.out.println("Customer ID: " + customerId);
                    System.out.println("Name: " + getFullName());
                    System.out.println("Username: " + getUsername());
                    System.out.println("Contact: " + contactNumber);
                    break;
                case 9:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void makeReservation() {
        Main.showSchedules();

        String id = Main.readText("Enter Schedule ID: ");
        Schedule schedule = Main.findSchedule(id);

        if (schedule == null || !Main.manager.isAvailable(schedule)) {
            System.out.println("Schedule unavailable.");
            return;
        }

        String purpose = Main.readText("Purpose of Reservation: ");

        Reservation r = Main.manager.addReservation(
            customerId, schedule, purpose
        );

        System.out.println("Reservation submitted!");
        System.out.println("Reference: " + r.getReservationId());
        System.out.println("Status: PENDING");
    }

    private void viewReservations(String filter) {
        boolean found = false;

        for (Reservation r : Main.manager.getReservations()) {
            if (r.getCustomerId().equals(customerId)
                    && (filter.equals("ALL") || r.getStatus().equals(filter))) {
                r.displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No reservations found.");
        }
    }

    private void updateReservation() {
        viewReservations("PENDING");

        String id = Main.readText("Reservation Reference: ");
        Reservation r = Main.manager.findReservation(id);

        if (r == null || !r.getCustomerId().equals(customerId)
                || !r.getStatus().equals("PENDING")) {
            System.out.println("Reservation cannot be updated.");
            return;
        }

        Main.showSchedules();
        Schedule newSchedule = Main.findSchedule(
            Main.readText("New Schedule ID: ")
        );

        if (newSchedule == null || !Main.manager.isAvailable(newSchedule)) {
            System.out.println("Schedule unavailable.");
            return;
        }

        r.setSchedule(newSchedule);
        System.out.println("Reservation updated.");
    }

    private void cancelReservation() {
        viewReservations("ALL");

        String id = Main.readText("Reservation Reference: ");
        Reservation r = Main.manager.findReservation(id);

        if (r == null || !r.getCustomerId().equals(customerId)
                || !r.getStatus().equals("PENDING")) {
            System.out.println("Reservation cannot be cancelled.");
            return;
        }

        r.setStatus("CANCELLED");
        System.out.println("Reservation cancelled.");
    }
}
