package com.epam.reservation.service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.epam.reservation.dto.ReservationDto;
import com.epam.reservation.entity.Reservation;
import com.epam.reservation.exception.ReservationNotFoundException;
import com.epam.reservation.feing.client.GuestFeignClient;
import com.epam.reservation.feing.client.HotelFeignClient;
import com.epam.reservation.feing.client.PaymentFeignClient;
import com.epam.reservation.mapper.ReservationMapper;
import com.epam.reservation.model.ApiResponse;
import com.epam.reservation.model.Hotel;
import com.epam.reservation.model.Payment;
import com.epam.reservation.model.Room;
import com.epam.reservation.model.User;
import com.epam.reservation.repository.ReservationRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ReservationServiceImpl implements ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private GuestFeignClient guestFeignClient;

    @Autowired
    private HotelFeignClient hotelFeignClient;

    @Autowired
    private PaymentFeignClient paymentFeignClient;

    @Autowired
    private KafkaTemplate<String, Reservation> kakfaProducer;

    @Autowired
    private ReservationMapper reservationMapper;   // ✅ MAPSTRUCT INJECTION (IMPORTANT)

    // ✅ ADD RESERVATION
    @CircuitBreaker(name = "guest-service", fallbackMethod = "addReservationFallback")
    public ResponseEntity<ApiResponse<Reservation>> addReservation(ReservationDto reservationDto) {
        log.info("Entered {}", getClass().getName());

        // ✅ Fetch Guest, Hotel & Payment details
        User user = getGuestDetails(reservationDto);
        Hotel hotel = getHotelDetails(reservationDto);
        Payment payment = getPaymentDetials(reservationDto.getPayment()).getBody();

        // ✅ MAPSTRUCT DTO → ENTITY
        Reservation reservation = reservationMapper.toEntity(reservationDto);

        // ✅ Set User ID
        if (user != null) {
            reservation.setUserId(user.getId());
        }

        // ✅ Set Hotel ID + Room Number
        if (hotel != null) {
            reservation.setHotelId(hotel.getId());

            for (Room room : hotel.getRooms()) {
                if (room.getIsActive()
                        && room.getRoomType().getRoomName()
                        .equalsIgnoreCase(reservationDto.getRoomType())) {
                    reservation.setRoomNumber(room.getRoomNumber());
                    break;
                }
            }
        }

        // ✅ Set Payment ID
        if (payment != null) {
            reservation.setPaymentId(payment.getId());
        }

        // ✅ Save Reservation
        Reservation savedReservation = reservationRepository.save(reservation);

        // ✅ Kafka Producer
        kakfaProducer.send("reservationtopic", user.getUserName(), savedReservation);

        return new ResponseEntity<>(
                new ApiResponse<>(savedReservation, new Date(), "Reservation Created"),
                HttpStatus.CREATED
        );
    }

    // ✅ HOTEL DETAILS
    public Hotel getHotelDetails(ReservationDto reservationDto) {
        return hotelFeignClient
                .getHotelsByName(reservationDto.getHotelName())
                .getData();
    }

    // ✅ GUEST DETAILS
    public User getGuestDetails(ReservationDto reservationDto) {
        return guestFeignClient
                .getUserByUserName(reservationDto.getUserName())
                .getBody()
                .getData();
    }

    // ✅ FALLBACK METHOD
    public ResponseEntity<ApiResponse<Reservation>> addReservationFallback(
            ReservationDto reservationDto,
            Exception exception) {

        return new ResponseEntity<>(
                new ApiResponse<>(null, new Date(), exception.getMessage()),
                HttpStatus.SERVICE_UNAVAILABLE
        );
    }

    // ✅ PAYMENT DETAILS
    public ResponseEntity<Payment> getPaymentDetials(Payment payment) {
        return paymentFeignClient.addPayment(payment);
    }

    // ✅ GET RESERVATION BY ID
    public Reservation getReservationDetailsById(int reservationId) {
        Optional<Reservation> optionalReservation = reservationRepository.findById(reservationId);
        if (!optionalReservation.isPresent()) {
            throw new ReservationNotFoundException("Unable to find the Reservation");
        }
        return optionalReservation.get();
    }

    // ✅ GET ALL RESERVATIONS
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    // ✅ CANCEL RESERVATION
    public Reservation cancelReservation(ReservationDto reservationDto, int reservationId) {

        Reservation reservation = getReservationDetailsById(reservationId);

        // ✅ MAPSTRUCT DTO → ENTITY
        Reservation reservationEntity = reservationMapper.toEntity(reservationDto);

        reservation.setBookingStatus(reservationEntity.getBookingStatus());
        reservation.setIsActive(reservationEntity.getIsActive());

        return reservationRepository.save(reservation);
    }
}
