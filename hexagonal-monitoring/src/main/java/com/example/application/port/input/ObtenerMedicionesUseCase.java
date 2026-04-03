package com.example.application.port.input;

import com.example.domain.model.Medicion;
import java.util.List;

public interface ObtenerMedicionesUseCase {
    List<Medicion> ejecutar();
}
