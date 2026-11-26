package Talleres.Taller01;

public class RoomReservation {

    private String guest;
    private int roomNumber;
    private int numberOfNights;
    private double pricePerNight;

    public RoomReservation() {
        guest = "";
        roomNumber = 0;
        numberOfNights = 1;
        pricePerNight = 0.0;
    }

    public String getGuest() {
        return guest;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public int getNumberOfNights() {
        return numberOfNights;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public double getTotalCost() {
        return numberOfNights * pricePerNight;
    }

    public boolean setGuest(String guest) {
        if (!guest.isEmpty()) {
            this.guest = guest;
            return true;
        }

        return false;
    }

    public boolean setNumberOfNights(int numberOfNights) {
        if (numberOfNights > 0) {
            this.numberOfNights = numberOfNights;
            return true;
        }

        return false;
    }

    public boolean setPricePerNight(double pricePerNight) {
        if (pricePerNight > 0) {
            this.pricePerNight = pricePerNight;
            return true;
        }

        return false;
    }
}