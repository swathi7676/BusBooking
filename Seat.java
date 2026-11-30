public class Seat {
    private int seatNumber;
    private Passenger passenger;

    public Seat(int seatNumber) {
        this.seatNumber = seatNumber;
        this.passenger = null;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return passenger != null;
    }

    public boolean book(Passenger passenger) {
        if (isBooked()) {
            return false;
        }

        this.passenger = passenger;
        return true;
    }

    public String getPassengerName() {
        if (passenger == null) {
            return "";
        }

        return passenger.getName();
    }

    public void cancelBooking() {
        passenger = null;
    }
}