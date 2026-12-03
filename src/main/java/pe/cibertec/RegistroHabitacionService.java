package pe.cibertec;

import java.time.Clock;
import java.time.LocalDate;

public class RegistroHabitacionService {

    static final  String MSG_DATOS_REQUERIDOS = "Debe ingresar los datos solicitados";
    static final  String MSG_HABITACION_INVALIDA = "Ingrese una habitacion valida";
    static final  String MSG_NOMBRE_INVALIDO = "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
    static final  String MSG_FECHA_INVALIDA = "Debe ingresar una fecha valida";
    static final  String MSG_REGISTRO_EXITOSO = "El registro ha sido exitoso";

    static final  String REGEX_HABITACION = "[123][0-9]{2}";
    static final  String REGEX_NOMBRE = "\\p{L}{4,}";

    private final Clock clock;

    public RegistroHabitacionService(Clock clock) {
        this.clock = clock;
    }

    public String registrar(String habitacion, String cliente, LocalDate fecha) {
        if (hayCamposEnBlanco(habitacion, cliente, fecha)){
            return MSG_DATOS_REQUERIDOS;
        }
        if (!esHabitacionValida(habitacion)) {
            return MSG_HABITACION_INVALIDA;
        }
        if(!esNombreValido(cliente)){
            return MSG_NOMBRE_INVALIDO;
        }
        if (!esFechaValida(fecha)){
            return MSG_FECHA_INVALIDA;
        }
        return MSG_REGISTRO_EXITOSO ;
    }

    private boolean hayCamposEnBlanco(String habitacion, String cliente, LocalDate fecha) {
        return esBlanco(habitacion) || esBlanco(cliente) || fecha == null;
    }

    private boolean esBlanco(String texto) {
        return texto == null || texto.isBlank();
    }

    private boolean esHabitacionValida(String habitacion) {
        return habitacion.matches(REGEX_HABITACION);
    }

    private boolean esNombreValido(String cliente) {
        return cliente.matches(REGEX_NOMBRE);
    }

    private boolean esFechaValida(LocalDate fecha) {
        return fecha.isAfter(LocalDate.now(clock));
    }

}
