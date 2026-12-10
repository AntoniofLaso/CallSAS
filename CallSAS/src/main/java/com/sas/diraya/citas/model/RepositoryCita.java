package com.sas.diraya.citas.model;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryCita extends JpaRepository<Cita, Long> {

    // Devuelve las citas ordenadas por fecha y hora.
    List<Cita> findAllByOrderByFechaHoraAsc();
}
