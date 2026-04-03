package com.example.application.port.output;

import com.example.domain.model.Medicion;
import java.util.List;

public interface MedicionRepository {

    void guardar(Medicion medicion);

    List<Medicion> obtenerTodas();
}
