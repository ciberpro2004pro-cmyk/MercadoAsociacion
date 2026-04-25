package com.asociacion.gestion.repository;

import com.asociacion.gestion.entity.CuotaPago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CuotaRepository extends JpaRepository<CuotaPago, Integer> {

    // Este nombre le dice a Spring:
    // "Busca en la entidad Puesto el campo idPuesto y combínalo con el Estado"
    boolean existsByPuestoIdPuestoAndEstado(Integer idPuesto, String estado);
}