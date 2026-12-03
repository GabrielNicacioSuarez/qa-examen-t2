package pe.cibertec;

import org.junit.jupiter.api.Test;
import java.time.Clock;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RegistroHabitacionServiceTest {

    @Test
    void camposEnBlanco_debeMostrarMensajeDeDatosRequeridos() {
        Clock clock = Clock.systemDefaultZone();
        RegistroHabitacionService service = new RegistroHabitacionService(clock);

        String resultado = service.registrar("","", null);

        assertEquals("Debe ingresar los datos solicitados", resultado);
    }
}