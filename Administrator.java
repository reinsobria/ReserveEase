import java.time.LocalDate;

public class Administrator extends User {

    public Administrator(String id, String name,
                         String username, String password) {
        super(id, name, username, password);
    }

    @Override
    public void displayMenu() {
        while (true) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. View All Reservations");
            System.out.println("2. View Pending Reservations");
            System.out.println("3. Approve Reservation");
            System.out.println("4. Reject Reservation");
            System.out.println("5. View Schedules");
            System.out.println("6. Add Schedule");
            System.out.println("7. Remove Schedule");
            System.out.println("8. Search Reservation");
            System.out.println("9. Reservation Summary");
            System.out.println("10. Logout");

            int choice = Main.readInt("Choose: ");

            switch (choice) {
                case 1:
                    viewAllReservations("ALL");
                    break;
                case 2:
                    viewAllReservations("PENDING");
                    break;
                case 3:
                    changeStatus("APPROVED");
                    break;
                case 4:
                    changeStatus("REJECTED");
                    break;
                case 5:
                    Main.showSchedules();
                    break;
                case 6:
                    addSchedule();
                    break;
                case 7:
                    removeSchedule();
                    break;
                case 8:
                    searchReservation();
                    break;
                case 9:
                    showSummary();
                    break;
                case 10:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void viewAllReservations(String filter) {
        boolean found = false;

        for (Reservation r : Main.manager.getReservations()) {
            if (filter.equals("ALL") || r.getStatus().equals(filter)) {
                r.displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No reservations found.");
        }
    }

    private void changeStatus(String status) {
        viewAllReservations("PENDING");

        String id = Main.readText("Reservation Reference: ");
        Reservation r = Main.manager.findReservation(id);

        if (r == null || !r.getStatus().equals("PENDING")) {
            System.out.println("Pending reservation not found.");
            return;
        }

        r.setStatus(status);
        System.out.println("Reservation " + status.toLowerCase() + ".");
    }

    private void addSchedule() {
        String id = Main.readText("Schedule ID: ");

        if (Main.findSchedule(id) != null) {
            System.out.println("Schedule ID already exists.");
            return;
        }

        try {
            LocalDate date = LocalDate.parse(
                Main.readText("Date (YYYY-MM-DD): ")
            );
            String time = Main.readText("Time: ");

            Main.schedules.add(new Schedule(id, date, time));
            System.out.println("Schedule added.");
        } catch (Exception e) {
            System.out.println("Invalid date.");
        }
    }

    private void removeSchedule() {
        Main.showSchedules();

        String id = Main.readText("Schedule ID: ");
        Schedule s = Main.findSchedule(id);

        if (s == null || !Main.manager.isAvailable(s)) {
            System.out.println("Schedule cannot be removed.");
            return;
        }

        Main.schedules.remove(s);
        System.out.println("Schedule removed.");
    }

    private void searchReservation() {
        String id = Main.readText("Reservation Reference: ");
        Reservation r = Main.manager.findReservation(id);

        if (r == null) {
            System.out.println("Reservation not found.");
        } else {
            r.displayDetails();
        }
    }

    private void showSummary() {
        int pending = 0, approved = 0, rejected = 0, cancelled = 0;

        for (Reservation r : Main.manager.getReservations()) {
            switch (r.getStatus()) {
                case "PENDING": pending++; break;
                case "APPROVED": approved++; break;
                case "REJECTED": rejected++; break;
                case "CANCELLED": cancelled++; break;
            }
        }

        System.out.println("\n===== RESERVATION SUMMARY =====");
        System.out.println("Total: " + Main.manager.getReservations().size());
        System.out.println("Pending: " + pending);
        System.out.println("Approved: " + approved);
        System.out.println("Rejected: " + rejected);
        System.out.println("Cancelled: " + cancelled);
        System.out.println("Schedules: " + Main.schedules.size());
    }
}
