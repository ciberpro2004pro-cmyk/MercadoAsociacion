package com.asociacion.gestion.service.impl;

import com.asociacion.gestion.dto.TransferenciaRequestDTO;
import com.asociacion.gestion.entity.Puesto;
import com.asociacion.gestion.entity.Transferencia;
import com.asociacion.gestion.repository.CuotaRepository;
import com.asociacion.gestion.repository.PuestoRepository;
import com.asociacion.gestion.repository.SocioRepository;
import com.asociacion.gestion.repository.TransferenciaRepository;
import com.asociacion.gestion.service.TransferenciaService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class TransferenciaServiceImpl implements TransferenciaService {

    @Autowired
    private PuestoRepository puestoRepo;
    @Autowired private SocioRepository socioRepo;
    @Autowired private TransferenciaRepository transRepo;
    @Autowired private CuotaRepository cuotaRepo;

    @Override
    @Transactional
    public String realizarTraspaso(TransferenciaRequestDTO dto) {
        // 1. Buscar el puesto
        Puesto puesto = puestoRepo.findById(dto.getIdPuesto())
                .orElseThrow(() -> new RuntimeException("Puesto no encontrado"));

        // 2. REGLA DE NEGOCIO: Validar deudas del socio actual usando el nombre correcto del método
        boolean tieneDeudas = cuotaRepo.existsByPuestoIdPuestoAndEstado(dto.getIdPuesto(), "PENDIENTE");
        if (tieneDeudas) {
            return "ERROR: El puesto tiene deudas pendientes. No se puede transferir.";
        }

        // 3. Registrar la transferencia en el historial

        Transferencia t = new Transferencia();
        t.setPuesto(puesto);
        t.setSocioSaliente(puesto.getSocioActual());
        t.setSocioEntrante(socioRepo.getReferenceById(dto.getIdSocioEntrante()));
        t.setObservacion(dto.getObservacion());
        t.setCostoTransferencia(dto.getCostoTransferencia()); // ASIGNACIÓN DEL NUEVO CAMPO
        transRepo.save(t);

        // 4. Actualizar el dueño del puesto
        puesto.setSocioActual(t.getSocioEntrante());
        puestoRepo.save(puesto);

        return "Transferencia realizada con éxito. Generando PDF...";
    }
}