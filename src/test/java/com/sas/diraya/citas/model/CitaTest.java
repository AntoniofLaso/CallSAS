package com.sas.diraya.citas.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Pruebas de la entidad Cita")
class CitaTest {

    @Test
    @DisplayName("Debe inicializar una cita con estado pendiente")
    void shouldSetPendingStatusWhenAppointmentIsCreated() {
        // Arrange
        // Act
        Cita cita = new Cita();

        // Assert
        assertEquals(EstadoCita.PENDIENTE, cita.getEstado());
        assertNull(cita.getId());
    }

    @Test
    @DisplayName("Debe guardar y devolver los datos de una cita")
    void shouldGetAndSetAllAppointmentFields() {
        // Arrange
        Cita cita = new Cita();
        LocalDateTime fecha = LocalDateTime.of(2027, 1, 15, 9, 30);

        // Act
        cita.setId(1L);
        cita.setPacienteNombre("Paciente de prueba");
        cita.setEspecialidad("Cardiología");
        cita.setMedicoNombre("Dr. García");
        cita.setFechaHora(fecha);
        cita.setEstado(EstadoCita.ACEPTADA);

        // Assert
        assertEquals(1L, cita.getId());
        assertEquals("Paciente de prueba", cita.getPacienteNombre());
        assertEquals("Cardiología", cita.getEspecialidad());
        assertEquals("Dr. García", cita.getMedicoNombre());
        assertEquals(fecha, cita.getFechaHora());
        assertEquals(EstadoCita.ACEPTADA, cita.getEstado());
    }

    @Test
    @DisplayName("Debe mostrar la fecha con el formato día/mes/año y hora")
    void shouldFormatDateWhenDateIsAvailable() {
        // Arrange
        Cita cita = new Cita();
        cita.setFechaHora(LocalDateTime.of(2027, 1, 15, 9, 30));

        // Act
        String resultado = cita.getFechaHoraFormateada();

        // Assert
        assertEquals("15/01/2027 09:30", resultado);
    }

    @Test
    @DisplayName("Debe devolver texto vacío cuando la fecha no está informada")
    void shouldReturnEmptyTextWhenDateIsNull() {
        // Arrange
        Cita cita = new Cita();
        cita.setFechaHora(null);

        // Act
        String resultado = cita.getFechaHoraFormateada();

        // Assert
        assertTrue(resultado.isEmpty());
    }
}
