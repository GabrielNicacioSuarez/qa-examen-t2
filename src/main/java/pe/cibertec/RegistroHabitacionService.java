package pe.cibertec;

import java.time.Clock;
import java.time.LocalDate;

public class RegistroHabitacionService {

    private final Clock clock;

    public RegistroHabitacionService(Clock clock) {
        this.clock = clock;
    }

    public String registrar(String habitacion, String cliente, LocalDate fecha) {
        return null;
    }
}
