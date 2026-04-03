package com.example.infrastructure.adapter.output;

import com.example.application.port.output.MedicionRepository;
import com.example.domain.model.Medicion;

import java.util.ArrayList;
import java.util.List;

public class InMemoryMedicionRepository implements MedicionRepository {

    private final List<Medicion> almacenamiento = new ArrayList<>();

    @Override
    public void guardar(Medicion medicion) {
        almacenamiento.add(medicion);
        System.out.println("Guardado en memoria: " + medicion.getSensorId());
    }

    @Override
    public List<Medicion> obtenerTodas() {
        return almacenamiento;
    }
}
