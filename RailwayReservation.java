import java.util.*;

/*
 * Program 5: Railway Seat Reservation using Custom Exceptions,
 *            Multiple Catch Clauses and Finally Block
 */
class SeatNotAvailableException extends Exception {
    public SeatNotAvailableException(String msg) { super(msg); }
}

class InvalidSeatNumberException extends Exception {
    public InvalidSeatNumberException(String msg) { super(msg); }
}

class InvalidPassengerException extends RuntimeException {
    public InvalidPassengerException(String msg) { super(msg); }
}

class Train {
    private final String name;
    private final boolean[] seats;      // true = booked

    public Train(String name, int totalSeats) {
        this.name = name;
        this.seats = new boolean[totalSeats + 1];   // 1-indexed
    }

    public void reserve(String passenger, int seatNo)
            throws InvalidSeatNumberException, SeatNotAvailableException {
        if (passenger == null || passenger.trim().isEmpty())
            throw new InvalidPassengerException("Passenger name cannot be empty.");
        if (seatNo < 1 || seatNo >= seats.length)
            throw new InvalidSeatNumberException("Seat " + seatNo + " does not exist (1-" + (seats.length - 1) + ").");
        if (seats[seatNo])
            throw new SeatNotAvailableException("Seat " + seatNo + " is already booked.");
        seats[seatNo] = true;
        System.out.println("Seat " + seatNo + " reserved for " + passenger + " on " + name + ".");
    }

    public int availableSeats() {
        int c = 0;
        for (int i = 1; i < seats.length; i++) if (!seats[i]) c++;
        return c;
    }
}

public class RailwayReservation {
    static void attempt(Train train, String passenger, int seat) {
        System.out.println("\nTrying to book seat " + seat + " for '" + passenger + "'");
        try {
            train.reserve(passenger, seat);
        } catch (InvalidSeatNumberException e) {
            System.out.println("Invalid Seat Error : " + e.getMessage());
        } catch (SeatNotAvailableException e) {
            System.out.println("Unavailable Error  : " + e.getMessage());
        } catch (InvalidPassengerException e) {
            System.out.println("Passenger Error    : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected Error   : " + e);
        } finally {
            System.out.println("[finally] Request processed. Seats left: " + train.availableSeats());
        }
    }

    public static void main(String[] args) {
        Train train = new Train("Bengaluru Express", 5);
        attempt(train, "Hamdan", 3);      // success
        attempt(train, "Chirag", 3);      // already booked
        attempt(train, "Ravikiran", 9);   // invalid seat
        attempt(train, "  ", 2);          // invalid passenger
        attempt(train, "Anil", 5);        // success
    }
}
