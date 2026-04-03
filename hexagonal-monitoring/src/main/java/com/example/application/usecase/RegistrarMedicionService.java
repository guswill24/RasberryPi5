package com.example.application.usecase;

import com.example.application.port.input.RegistrarMedicionUseCase;
import com.example.application.port.output.MedicionRepository;
import com.example.application.port.output.NotificacionService;
import com.example.domain.model.Medicion;

public class RegistrarMedicionService implements RegistrarMedicionUseCase {

    private final MedicionRepository repo;
    private final NotificacionService noti;

    public RegistrarMedicionService(MedicionRepository r, NotificacionService n) {
        this.repo = r;
        this.noti = n;
    }

    public void ejecutar(Medicion m) {
        repo.guardar(m);

        if (m.getTemperatura() > 30) {
            noti.enviarAlerta("Temperatura alta");
        }
    }
}
