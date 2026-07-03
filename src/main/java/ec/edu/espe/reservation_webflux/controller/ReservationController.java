package ec.edu.espe.reservation_webflux.controller;

import ec.edu.espe.reservation_webflux.model.ReservationEvent;
import ec.edu.espe.reservation_webflux.util.ReservationFilters;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
public class ReservationController {

    @GetMapping("/api/reservations/stream")
    public Flux<ReservationEvent> streamReservations() {

        return Flux.just(

                        new ReservationEvent(
                                "R001",
                                "Juan Perez",
                                200.0,
                                List.of("juan@gmail.com")
                        ),

                        new ReservationEvent(
                                "R002",
                                "Maria Lopez",
                                -10.0,
                                List.of("maria@gmail.com")
                        ),

                        new ReservationEvent(
                                "R003",
                                "Carlos Ruiz",
                                350.0,
                                List.of("carlos@gmail.com")
                        ),

                        new ReservationEvent(
                                "R004",
                                "Ana Torres",
                                100.0,
                                List.of()
                        ),

                        new ReservationEvent(
                                "R005",
                                "Luis Vega",
                                500.0,
                                List.of("luis@gmail.com")
                        )

                )
                .filter(ReservationFilters.VALID_RESERVATION)
                .doOnNext(ReservationFilters.PRINT_EVENT)
                .defaultIfEmpty(
                        new ReservationEvent(
                                "000",
                                "Reserva por defecto",
                                0.0,
                                List.of("default@gmail.com")
                        )
                );
    }
}