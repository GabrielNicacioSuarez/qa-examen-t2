package pe.cibertec;

import org.junit.jupiter.api.Test;
import java.time.Clock;
import java.time.LocalDate;

import java.time.Instant;
import java.time.ZoneId;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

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

    @Test
    void fechaAnteriorHoy_debeMostrarMensajeDeFechaValida(){
        Clock clock = mock(Clock.class);
        when(clock.instant()).thenReturn(Instant.parse("2026-12-03T15:00:00Z"));
        when(clock.getZone()).thenReturn(ZoneId.of("America/Lima"));
        RegistroHabitacionService service = new RegistroHabitacionService(clock);

        String resultado = service.registrar("150","Gabriel", LocalDate.of(2026, 12 ,2));
        assertEquals("Debe ingresar una fecha valida", resultado);
    }

    @Test
    void datosValidos_debeMostrarMensajeDeRegistroExitoso(){
        Clock clock = mock(Clock.class);
        when( clock.instant()).thenReturn(Instant.parse("2026-12-03T15:00:00Z"));
        when(clock.getZone()).thenReturn(ZoneId.of("America/Lima"));
        RegistroHabitacionService service = new RegistroHabitacionService(clock);

        String resultado = service.registrar("150","Gabriel", LocalDate.of(2026, 12 ,10));
        assertEquals("El registro ha sido exitoso", resultado);
    }
}