package com.example.infrastructure.adapter.input;

import com.example.application.port.input.ObtenerMedicionesUseCase;
import com.google.gson.Gson;

import static spark.Spark.*;

public class RestMedicionController {

    private final ObtenerMedicionesUseCase useCase;
    private final Gson gson = new Gson();

    public RestMedicionController(ObtenerMedicionesUseCase useCase) {
        this.useCase = useCase;
    }

    public void start() {

        // 🔥 Puerto del servidor
        port(8081);

        // 🔥 CONFIGURACIÓN CORS (OBLIGATORIA)
        before((req, res) -> {
            res.header("Access-Control-Allow-Origin", "*");
            res.header("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
            res.header("Access-Control-Allow-Headers", "Content-Type");
        });

        // 🔥 Manejo de preflight (CORS)
        options("/*", (request, response) -> {
            response.header("Access-Control-Allow-Origin", "*");
            response.header("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
            response.header("Access-Control-Allow-Headers", "Content-Type");
            return "OK";
        });

        // 🔥 Endpoint principal
        get("/mediciones", (req, res) -> {
            res.type("application/json");
            return gson.toJson(useCase.ejecutar());
        });

        System.out.println("🌐 API REST iniciada en http://localhost:8081/mediciones");
    }
}
