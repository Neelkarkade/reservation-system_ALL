package com.reservationapp.config;

import com.reservationapp.entity.*;
import com.reservationapp.repository.TripRepository;
import com.reservationapp.repository.UserRepository;
import com.reservationapp.service.TripService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final UserRepository userRepository;
    private final TripRepository tripRepository;
    private final PasswordEncoder passwordEncoder;
    private final TripService tripService;

    public DataInitializer(UserRepository userRepository,
                           TripRepository tripRepository,
                           PasswordEncoder passwordEncoder,
                           TripService tripService) {
        this.userRepository = userRepository;
        this.tripRepository = tripRepository;
        this.passwordEncoder = passwordEncoder;
        this.tripService = tripService;
    }

    @Override
    public void run(String... args) {
        seedUsers();
        seedTrips();
    }

    private void seedUsers() {
        if (userRepository.count() > 0) {
            return;
        }
        User admin = new User();
        admin.setName("Admin User");
        admin.setEmail("admin@reservation.com");
        admin.setPassword(passwordEncoder.encode("Admin@123"));
        admin.setPhone("9990001111");
        admin.setRole(UserRole.ADMIN);
        userRepository.save(admin);

        User user = new User();
        user.setName("Demo Traveller");
        user.setEmail("user@reservation.com");
        user.setPassword(passwordEncoder.encode("User@123"));
        user.setPhone("9876543210");
        user.setRole(UserRole.USER);
        userRepository.save(user);
        log.info("Seeded demo users admin@reservation.com and user@reservation.com");
    }

    private void seedTrips() {
        if (tripRepository.count() > 0) {
            return;
        }
        LocalDateTime day = LocalDateTime.of(2026, 9, 28, 6, 0);
        List<Trip> trips = List.of(
                trip(TransportMode.BUS, "KSRTC Airavat", "KA-101", "Bangalore", "Chennai", day.withHour(6), day.withHour(12), "899", 20),
                trip(TransportMode.BUS, "RedBus Express", "KA-202", "Bangalore", "Hyderabad", day.plusDays(1).withHour(21), day.plusDays(2).withHour(6), "1299", 24),
                trip(TransportMode.BUS, "Orange Travels", "AP-303", "Hyderabad", "Pune", day.plusDays(2).withHour(19), day.plusDays(3).withHour(7), "1499", 18),
                trip(TransportMode.BUS, "SRS Travels", "TN-404", "Chennai", "Bangalore", day.withHour(22), day.plusDays(1).withHour(5), "799", 22),
                trip(TransportMode.TRAIN, "Shatabdi Express", "12007", "Chennai", "Bangalore", day.withHour(6).withMinute(0), day.withHour(11), "1450", 30),
                trip(TransportMode.TRAIN, "Rajdhani Express", "12951", "Mumbai", "Delhi", day.plusDays(1).withHour(16), day.plusDays(2).withHour(8), "2890", 32),
                trip(TransportMode.TRAIN, "Vande Bharat", "20634", "Delhi", "Mumbai", day.plusDays(2).withHour(6), day.plusDays(2).withHour(14), "3200", 28),
                trip(TransportMode.TRAIN, "Duronto Express", "12213", "Bangalore", "Delhi", day.plusDays(3).withHour(11), day.plusDays(4).withHour(10), "2100", 26),
                trip(TransportMode.FLIGHT, "IndiGo", "6E-202", "Bangalore", "Delhi", day.withHour(8), day.withHour(10).withMinute(45), "4500", 18),
                trip(TransportMode.FLIGHT, "Air India", "AI-505", "Mumbai", "Chennai", day.plusDays(1).withHour(14), day.plusDays(1).withHour(16).withMinute(10), "5200", 16),
                trip(TransportMode.FLIGHT, "Vistara", "UK-812", "Delhi", "Hyderabad", day.plusDays(2).withHour(9), day.plusDays(2).withHour(11).withMinute(20), "6100", 20),
                trip(TransportMode.FLIGHT, "IndiGo", "6E-441", "Hyderabad", "Bangalore", day.plusDays(3).withHour(18), day.plusDays(3).withHour(19).withMinute(15), "3800", 16)
        );
        for (Trip t : trips) {
            Trip saved = tripRepository.save(t);
            tripService.generateSeats(saved);
        }
        log.info("Seeded {} trips with seats", trips.size());
    }

    private Trip trip(TransportMode mode, String operator, String code, String source, String dest,
                      LocalDateTime dep, LocalDateTime arr, String fare, int capacity) {
        Trip t = new Trip();
        t.setMode(mode);
        t.setOperatorName(operator);
        t.setTripCode(code);
        t.setSource(source);
        t.setDestination(dest);
        t.setDepartureAt(dep);
        t.setArrivalAt(arr);
        t.setFare(new BigDecimal(fare));
        t.setSeatCapacity(capacity);
        t.setStatus(TripStatus.ACTIVE);
        return t;
    }
}
