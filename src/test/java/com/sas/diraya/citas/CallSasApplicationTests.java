package com.sas.diraya.citas;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import com.sas.diraya.citas.model.Cita;
import com.sas.diraya.citas.model.EstadoCita;
import com.sas.diraya.citas.model.RepositoryCita;

@DisplayName("Pruebas de integración de CallSAS")
@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:citas_test")
@AutoConfigureMockMvc
class CallSasApplicationTests {

    @Autowired
    private RepositoryCita repositoryCita;

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("Debe iniciar correctamente el contexto de Spring")
    void contextLoads() {
        // Arrange y Act: Spring inicia el contexto antes de ejecutar el test.
        // Assert
        assertNotNull(repositoryCita);
    }

    @Test
    @DisplayName("Debe mostrar el listado de citas")
    void muestraElListadoDeCitas() throws Exception {
        // Arrange
        // Act y Assert
        mockMvc.perform(get("/citas"))
                .andExpect(status().isOk())
                .andExpect(view().name("citas/lista"));
    }

    @Test
    @DisplayName("Debe mostrar el formulario de una cita nueva")
    void muestraElFormularioDeNuevaCita() throws Exception {
        // Arrange
        // Act y Assert
        mockMvc.perform(get("/citas/nueva"))
                .andExpect(status().isOk())
                .andExpect(view().name("citas/formulario"));
    }

    @Test
    @DisplayName("Debe guardar una cita en la base de datos H2")
    void guardaUnaCitaEnLaBaseDeDatos() {
        // Arrange
        Cita cita = new Cita();
        cita.setPacienteNombre("Paciente de prueba");
        cita.setEspecialidad("Cardiología");
        cita.setMedicoNombre("Dra. García");
        cita.setFechaHora(LocalDateTime.of(2027, 1, 15, 9, 30));
        cita.setEstado(EstadoCita.PENDIENTE);

        // Act
        Cita citaGuardada = repositoryCita.save(cita);

        // Assert
        assertNotNull(citaGuardada.getId());
        assertTrue(repositoryCita.findById(citaGuardada.getId()).isPresent());
    }
}
