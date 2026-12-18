package com.sas.diraya.citas.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas del servicio de citas")
class CitaServiceTest {

    @Mock
    private RepositoryCita repositoryCita;

    @InjectMocks
    private CitaService citaService;

    @Test
    @DisplayName("Debe devolver todas las citas ordenadas por fecha")
    void shouldReturnAllAppointmentsWhenRequested() {
        // Arrange
        List<Cita> citas = List.of(new Cita(), new Cita());
        when(repositoryCita.findAllByOrderByFechaHoraAsc()).thenReturn(citas);

        // Act
        List<Cita> resultado = citaService.getAllCitas();

        // Assert
        assertSame(citas, resultado);
        verify(repositoryCita).findAllByOrderByFechaHoraAsc();
    }

    @Test
    @DisplayName("Debe devolver una cita cuando existe su identificador")
    void shouldReturnAppointmentWhenIdExists() {
        // Arrange
        Cita cita = new Cita();
        when(repositoryCita.findById(1L)).thenReturn(Optional.of(cita));

        // Act
        Optional<Cita> resultado = citaService.getCita(1L);

        // Assert
        assertTrue(resultado.isPresent());
        assertSame(cita, resultado.get());
        verify(repositoryCita).findById(1L);
    }

    @Test
    @DisplayName("Debe devolver un Optional vacío cuando la cita no existe")
    void shouldReturnEmptyWhenIdDoesNotExist() {
        // Arrange
        when(repositoryCita.findById(99L)).thenReturn(Optional.empty());

        // Act
        Optional<Cita> resultado = citaService.getCita(99L);

        // Assert
        assertTrue(resultado.isEmpty());
        verify(repositoryCita).findById(99L);
    }

    @Test
    @DisplayName("Debe guardar una cita nueva con estado pendiente por defecto")
    void shouldSaveNewAppointmentWithPendingStatusWhenStatusIsNull() {
        // Arrange
        Cita cita = crearCita();
        cita.setId(25L);
        cita.setEstado(null);
        when(repositoryCita.saveAndFlush(cita)).thenReturn(cita);

        // Act
        Cita resultado = citaService.addCita(cita);

        // Assert
        assertSame(cita, resultado);
        assertNull(cita.getId());
        assertEquals(EstadoCita.PENDIENTE, cita.getEstado());
        verify(repositoryCita).saveAndFlush(cita);
    }

    @Test
    @DisplayName("Debe conservar el estado indicado al guardar una cita")
    void shouldKeepProvidedStatusWhenSavingAppointment() {
        // Arrange
        Cita cita = crearCita();
        cita.setEstado(EstadoCita.ACEPTADA);
        when(repositoryCita.saveAndFlush(cita)).thenReturn(cita);

        // Act
        Cita resultado = citaService.addCita(cita);

        // Assert
        assertSame(cita, resultado);
        assertEquals(EstadoCita.ACEPTADA, resultado.getEstado());
        verify(repositoryCita).saveAndFlush(cita);
    }

    @Test
    @DisplayName("Debe actualizar los datos de una cita existente")
    void shouldUpdateAppointmentWhenIdExists() {
        // Arrange
        Cita citaGuardada = crearCita();
        Cita nuevosDatos = crearCita();
        nuevosDatos.setPacienteNombre("Paciente actualizado");
        nuevosDatos.setEspecialidad("Neurología");
        nuevosDatos.setMedicoNombre("Dra. López");
        nuevosDatos.setFechaHora(LocalDateTime.of(2027, 2, 10, 11, 0));
        nuevosDatos.setEstado(EstadoCita.CANCELADA);

        when(repositoryCita.findById(1L)).thenReturn(Optional.of(citaGuardada));
        when(repositoryCita.saveAndFlush(citaGuardada)).thenReturn(citaGuardada);

        // Act
        Optional<Cita> resultado = citaService.updateCita(1L, nuevosDatos);

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals("Paciente actualizado", citaGuardada.getPacienteNombre());
        assertEquals("Neurología", citaGuardada.getEspecialidad());
        assertEquals("Dra. López", citaGuardada.getMedicoNombre());
        assertEquals(LocalDateTime.of(2027, 2, 10, 11, 0), citaGuardada.getFechaHora());
        assertEquals(EstadoCita.CANCELADA, citaGuardada.getEstado());
        verify(repositoryCita).saveAndFlush(citaGuardada);
    }

    @Test
    @DisplayName("Debe conservar el estado anterior si no se indica uno nuevo")
    void shouldKeepPreviousStatusWhenUpdatingWithNullStatus() {
        // Arrange
        Cita citaGuardada = crearCita();
        citaGuardada.setEstado(EstadoCita.ACEPTADA);
        Cita nuevosDatos = crearCita();
        nuevosDatos.setEstado(null);

        when(repositoryCita.findById(2L)).thenReturn(Optional.of(citaGuardada));
        when(repositoryCita.saveAndFlush(citaGuardada)).thenReturn(citaGuardada);

        // Act
        Optional<Cita> resultado = citaService.updateCita(2L, nuevosDatos);

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals(EstadoCita.ACEPTADA, resultado.get().getEstado());
        verify(repositoryCita).saveAndFlush(citaGuardada);
    }

    @Test
    @DisplayName("No debe actualizar una cita que no existe")
    void shouldNotUpdateAppointmentWhenIdDoesNotExist() {
        // Arrange
        Cita nuevosDatos = crearCita();
        when(repositoryCita.findById(99L)).thenReturn(Optional.empty());

        // Act
        Optional<Cita> resultado = citaService.updateCita(99L, nuevosDatos);

        // Assert
        assertTrue(resultado.isEmpty());
        verify(repositoryCita).findById(99L);
    }

    @Test
    @DisplayName("Debe eliminar una cita cuando existe")
    void shouldDeleteAppointmentWhenIdExists() {
        // Arrange
        when(repositoryCita.existsById(1L)).thenReturn(true);

        // Act
        boolean resultado = citaService.removeCitaID(1L);

        // Assert
        assertTrue(resultado);
        verify(repositoryCita).existsById(1L);
        verify(repositoryCita).deleteById(1L);
    }

    @Test
    @DisplayName("No debe eliminar una cita que no existe")
    void shouldNotDeleteAppointmentWhenIdDoesNotExist() {
        // Arrange
        when(repositoryCita.existsById(99L)).thenReturn(false);

        // Act
        boolean resultado = citaService.removeCitaID(99L);

        // Assert
        assertFalse(resultado);
        verify(repositoryCita).existsById(99L);
    }

    private Cita crearCita() {
        Cita cita = new Cita();
        cita.setPacienteNombre("Paciente de prueba");
        cita.setEspecialidad("Cardiología");
        cita.setMedicoNombre("Dr. García");
        cita.setFechaHora(LocalDateTime.of(2027, 1, 15, 9, 30));
        cita.setEstado(EstadoCita.PENDIENTE);
        return cita;
    }
}
