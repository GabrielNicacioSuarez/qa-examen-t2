package pe.cibertec;

import java.time.Clock;
import java.time.LocalDate;

public class RegistroHabitacionService {

    static final  String MSG_DATOS_REQUERIDOS = "Debe ingresar los datos solicitados";

    private final Clock clock;

    public RegistroHabitacionService(Clock clock) {
        this.clock = clock;
    }

    public String registrar(String habitacion, String cliente, LocalDate fecha) {
        if (hayCamposEnBlanco(habitacion, cliente, fecha)){
            return MSG_DATOS_REQUERIDOS;
        }
        return null;
    }

    private boolean hayCamposEnBlanco(String habitacion, String cliente, LocalDate fecha) {
        return esBlanco(habitacion) || esBlanco(cliente) || fecha == null;
    }

    private boolean esBlanco(String texto) {
        return texto == null || texto.isBlank();
    }
}
