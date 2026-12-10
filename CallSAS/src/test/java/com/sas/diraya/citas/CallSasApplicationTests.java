package com.sas.diraya.citas;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;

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

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:citas_test")
@AutoConfigureMockMvc
class CallSasApplicationTests {

    @Autowired
    private RepositoryCita repositoryCita;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void muestraElListadoDeCitas() throws Exception {
        mockMvc.perform(get("/citas"))
                .andExpect(status().isOk())
                .andExpect(view().name("citas/lista"));
    }

    @Test
    void muestraElFormularioDeNuevaCita() throws Exception {
        mockMvc.perform(get("/citas/nueva"))
                .andExpect(status().isOk())
                .andExpect(view().name("citas/formulario"));
    }

    @Test
    void guardaUnaCitaEnLaBaseDeDatos() {
        Cita cita = new Cita();
        cita.setPacienteNombre("Paciente de prueba");
        cita.setEspecialidad("Cardiología");
        cita.setMedicoNombre("Dra. García");
        cita.setFechaHora(LocalDateTime.of(2027, 1, 15, 9, 30));
        cita.setEstado(EstadoCita.PENDIENTE);

        Cita citaGuardada = repositoryCita.save(cita);

        assertNotNull(citaGuardada.getId());
        assertTrue(repositoryCita.findById(citaGuardada.getId()).isPresent());
    }
}
