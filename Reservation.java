public class Reservation {
    private String reservationId;
    private String customerId;
    private Schedule schedule;
    private String purpose;
    private String status;

    public Reservation(String reservationId, String customerId,
                       Schedule schedule, String purpose) {
        this.reservationId = reservationId;
        this.customerId = customerId;
        this.schedule = schedule;
        this.purpose = purpose;
        this.status = "PENDING";
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Schedule getSchedule() {
        return schedule;
    }

    public void setSchedule(Schedule schedule) {
        this.schedule = schedule;
    }

    public void displayDetails() {
        System.out.println("\n------------------------");
        System.out.println("Reference: " + reservationId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Date: " + schedule.getDate());
        System.out.println("Time: " + schedule.getTime());
        System.out.println("Purpose: " + purpose);
        System.out.println("Status: " + status);
        System.out.println("------------------------");
    }
}
