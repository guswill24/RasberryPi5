package com.example;

import com.example.application.usecase.*;
import com.example.infrastructure.adapter.input.*;
import com.example.infrastructure.adapter.output.*;

public class Main {

    public static void main(String[] args) throws Exception {

        System.out.println("Iniciando aplicación...");

        var repo = new PostgresMedicionRepository();
        var noti = new ConsoleNotificacionService();

        var registrarUseCase = new RegistrarMedicionService(repo, noti);
        var obtenerUseCase = new ObtenerMedicionesService(repo);

        // 🔥 MQTT EN HILO PRINCIPAL
        var mqtt = new MqttMedicionAdapter(registrarUseCase);
        mqtt.start();

        // 🔥 REST EN HILO SEPARADO
        new Thread(() -> {
            var rest = new RestMedicionController(obtenerUseCase);
            rest.start();
        }).start();

        System.out.println("Sistema listo:");
        System.out.println("- Escuchando MQTT 📡");
        System.out.println("- API REST disponible 🌐");

        // mantener app viva
        Thread.sleep(Long.MAX_VALUE);
    }
}
