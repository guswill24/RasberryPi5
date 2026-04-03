package com.example.infrastructure.adapter.output;

import com.example.application.port.output.NotificacionService;

public class ConsoleNotificacionService implements NotificacionService {

    public void enviarAlerta(String mensaje) {
        System.out.println("ALERTA: " + mensaje);
    }
}
