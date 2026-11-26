package Talleres.Taller01;

public class TestRoomReservation {

    public static void main(String[] args) {

        RoomReservation reservation = new RoomReservation();

        reservation.setGuest("Maria");
        reservation.setNumberOfNights(3);
        reservation.setPricePerNight(150000);

        System.out.println("Guest: " + reservation.getGuest());
        System.out.println("Room number: " + reservation.getRoomNumber());
        System.out.println("Number of nights: " + reservation.getNumberOfNights());
        System.out.println("Price per night: " + reservation.getPricePerNight());
        System.out.println("Total cost: " + reservation.getTotalCost());

        System.out.println();

        System.out.println("Change nights: "
                + reservation.setNumberOfNights(5));

        System.out.println("Total cost: " + reservation.getTotalCost());

        System.out.println("Change price: "
                + reservation.setPricePerNight(200000));

        System.out.println("Total cost: " + reservation.getTotalCost());

        System.out.println();

        System.out.println("Invalid nights: "
                + reservation.setNumberOfNights(0));

        System.out.println("Invalid price: "
                + reservation.setPricePerNight(-50000));

        System.out.println("Total cost: " + reservation.getTotalCost());
    }
}