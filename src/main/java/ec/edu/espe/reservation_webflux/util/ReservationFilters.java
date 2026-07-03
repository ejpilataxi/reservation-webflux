package ec.edu.espe.reservation_webflux.util;

import ec.edu.espe.reservation_webflux.model.ReservationEvent;

import java.util.function.Consumer;
import java.util.function.Predicate;

public class ReservationFilters {

    public static Predicate<ReservationEvent> VALID_RESERVATION =
            reservation ->
                    reservation.getPrice() > 0 &&
                            !reservation.getEmails().isEmpty();

    public static Consumer<ReservationEvent> PRINT_EVENT =
            reservation ->
                    System.out.println("Evento procesado: " + reservation.getPassengerName());

}