package com.example.application.usecase;

import com.example.application.port.input.ObtenerMedicionesUseCase;
import com.example.application.port.output.MedicionRepository;
import com.example.domain.model.Medicion;

import java.util.List;

public class ObtenerMedicionesService implements ObtenerMedicionesUseCase {

    private final MedicionRepository repository;

    public ObtenerMedicionesService(MedicionRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Medicion> ejecutar() {
        return repository.obtenerTodas();
    }
}
