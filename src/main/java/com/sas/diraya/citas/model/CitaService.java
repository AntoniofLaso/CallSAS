package com.sas.diraya.citas.model;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class CitaService {

    private final RepositoryCita repositoryCita;

    public CitaService(RepositoryCita repositoryCita) {
        this.repositoryCita = repositoryCita;
    }

    // Devuelve todas las citas ordenadas por fecha.
    public List<Cita> getAllCitas() {
        return repositoryCita.findAllByOrderByFechaHoraAsc();
    }

    // Busca una cita por su identificador.
    public Optional<Cita> getCita(Long id) {
        return repositoryCita.findById(id);
    }

    // Guarda una cita nueva.
    public Cita addCita(Cita cita) {
        cita.setId(null);
        if (cita.getEstado() == null) {
            cita.setEstado(EstadoCita.PENDIENTE);
        }
        return repositoryCita.saveAndFlush(cita);
    }

    // Actualiza los datos de una cita existente.
    public Optional<Cita> updateCita(Long id, Cita datosCita) {
        return repositoryCita.findById(id).map(cita -> {
            cita.setPacienteNombre(datosCita.getPacienteNombre());
            cita.setEspecialidad(datosCita.getEspecialidad());
            cita.setMedicoNombre(datosCita.getMedicoNombre());
            cita.setFechaHora(datosCita.getFechaHora());

            if (datosCita.getEstado() != null) {
                cita.setEstado(datosCita.getEstado());
            }

            return repositoryCita.saveAndFlush(cita);
        });
    }

    // Elimina una cita si existe.
    public boolean removeCitaID(Long id) {
        if (!repositoryCita.existsById(id)) {
            return false;
        }

        repositoryCita.deleteById(id);
        return true;
    }
}
