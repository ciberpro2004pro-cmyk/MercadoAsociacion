package com.asociacion.gestion.service.impl;

import com.asociacion.gestion.entity.*;
import com.asociacion.gestion.repository.*;
import com.asociacion.gestion.service.CobranzaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CobranzaServiceImpl implements CobranzaService {

    @Autowired private ServicioRepository servicioRepo;
    @Autowired private PuestoRepository puestoRepo;
    @Autowired private CuotaRepository cuotaRepo;

    @Override
    public void generarCobrosMensuales(Integer mes, Integer anio) {
        List<Servicio> servicios = servicioRepo.findAll();
        List<Puesto> puestos = puestoRepo.findAll();

        // Validar para evitar división por cero si no hay puestos
        if (puestos.isEmpty()) return;

        double totalPuestos = (double) puestos.size();

        for (Servicio serv : servicios) {
            double montoCuota = 0;

            // USA ESTA COMPARACIÓN DIRECTA (Asegúrate que TipoCobro sea el Enum)
            if (serv.getTipoCobro() == TipoCobro.PRORRATEO) {
                montoCuota = serv.getCostoTotalExterno() / totalPuestos;
            } else {
                montoCuota = serv.getMontoFijoPuesto();
            }

            for (Puesto p : puestos) {
                CuotaPago cuota = new CuotaPago();
                cuota.setPuesto(p);
                cuota.setServicio(serv);
                cuota.setMes(mes);
                cuota.setAnio(anio);
                cuota.setMonto(montoCuota);
                cuota.setEstado("PENDIENTE");
                cuotaRepo.save(cuota);
            }

        }
    }
}