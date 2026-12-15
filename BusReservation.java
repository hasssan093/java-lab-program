/*
 * Program 7: Bus Reservation System using Synchronization
 *            and Demonstration of Race Condition Handling
 */
class Bus {
    private int availableSeats;
    private int bookedCount = 0;

    public Bus(int seats) { this.availableSeats = seats; }

    // NOT synchronized: causes race condition (overbooking)
    public void bookUnsafe(String passenger) {
        if (availableSeats > 0) {
            pause();                       // widen the race window
            availableSeats--;
            bookedCount++;
        }
    }

    // synchronized: only one thread at a time can book
    public synchronized void bookSafe(String passenger) {
        if (availableSeats > 0) {
            pause();
            availableSeats--;
            bookedCount++;
        }
    }

    private void pause() {
        try { Thread.sleep(5); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    public int getAvailableSeats() { return availableSeats; }
    public int getBookedCount() { return bookedCount; }
}

class Passenger extends Thread {
    private final Bus bus;
    private final boolean safe;

    public Passenger(Bus bus, String name, boolean safe) {
        super(name);
        this.bus = bus;
        this.safe = safe;
    }

    @Override
    public void run() {
        if (safe) bus.bookSafe(getName());
        else bus.bookUnsafe(getName());
    }
}

public class BusReservation {
    static void simulate(boolean safe, int seats, int passengers) throws InterruptedException {
        Bus bus = new Bus(seats);
        Thread[] threads = new Thread[passengers];
        for (int i = 0; i < passengers; i++) {
            threads[i] = new Passenger(bus, "Passenger-" + (i + 1), safe);
            threads[i].start();
        }
        for (Thread t : threads) t.join();
        System.out.println("Seats available : " + seats);
        System.out.println("Passengers tried: " + passengers);
        System.out.println("Tickets booked  : " + bus.getBookedCount()
                + (bus.getBookedCount() > seats ? "  <-- OVERBOOKED (race condition!)" : "  (correct)"));
        System.out.println("Seats remaining : " + bus.getAvailableSeats());
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("===== WITHOUT SYNCHRONIZATION (Race Condition) =====");
        simulate(false, 5, 20);
        System.out.println("\n===== WITH SYNCHRONIZATION (Race Condition Handled) =====");
        simulate(true, 5, 20);
    }
}
