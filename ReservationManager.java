
import java.util.ArrayList;

public class ReservationManager {
    private ArrayList<Reservation> reservations = new ArrayList<>();
    private int nextNumber = 1001;

    public Reservation addReservation(String customerId,
                                      Schedule schedule, String purpose) {
        Reservation r = new Reservation(
            "RE" + nextNumber++,
            customerId,
            schedule,
            purpose
        );

        reservations.add(r);
        return r;
    }

    public Reservation findReservation(String id) {
        for (Reservation r : reservations) {
            if (r.getReservationId().equalsIgnoreCase(id)) {
                return r;
            }
        }
        return null;
    }

    public boolean isAvailable(Schedule schedule) {
        return checkAvailability(schedule);
    }

    private boolean checkAvailability(Schedule schedule) {
        for (Reservation r : reservations) {
            boolean same = r.getSchedule().getId().equalsIgnoreCase(schedule.getId());
            boolean active = r.getStatus().equals("PENDING")
                    || r.getStatus().equals("APPROVED");

            if (same && active) {
                return false;
            }
        }
        return true;
    }

    public ArrayList<Reservation> getReservations() {
        return reservations;
    }
}
