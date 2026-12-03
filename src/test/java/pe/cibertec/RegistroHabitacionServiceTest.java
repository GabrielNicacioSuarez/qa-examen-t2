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

    @Test
    void habitacionInvalida_debeMostrarMensajeDeHabitacionValida(){
        Clock clock = Clock.systemDefaultZone();
        RegistroHabitacionService service = new RegistroHabitacionService(clock);

        String resultado = service.registrar("450","Gabriel", LocalDate.of(2030, 1 ,1));
        assertEquals("Ingrese una habitacion valida", resultado);
    }

    @Test
    void nombreClienteCorto_debeMostrarMensajeDeCuatroCaracteres(){
        Clock clock = Clock.systemDefaultZone();
        RegistroHabitacionService service = new RegistroHabitacionService(clock);

        String resultado = service.registrar("150","Ana", LocalDate.of(2030, 1 ,1));
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
    }


}