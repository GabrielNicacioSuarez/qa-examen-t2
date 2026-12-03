package pe.cibertec;

import java.time.Clock;
import java.time.LocalDate;

public class RegistroHabitacionService {

    private final Clock clock;

    public RegistroHabitacionService(Clock clock) {
        this.clock = clock;
    }

    public String registrar(String habitacion, String cliente, LocalDate fecha) {
        if (habitacion == null || habitacion.isBlank() || cliente == null || cliente.isBlank() || fecha == null) {
            return "Debe ingresar los datos solicitados";
        }
        return null;
    }
}
