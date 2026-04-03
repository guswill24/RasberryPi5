package com.example.infrastructure.adapter.output;

import com.example.application.port.output.MedicionRepository;
import com.example.domain.model.Medicion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PostgresMedicionRepository implements MedicionRepository {

    private final String url = "jdbc:postgresql://localhost:5432/sensores_db";
    private final String user = "postgres";
    private final String password = "postgres";

    @Override
    public void guardar(Medicion medicion) {

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            String sql = "INSERT INTO mediciones(sensor_id, temperatura) VALUES (?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, medicion.getSensorId());
            stmt.setDouble(2, medicion.getTemperatura());

            stmt.executeUpdate();

            System.out.println("Guardado en PostgreSQL");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Medicion> obtenerTodas() {

        List<Medicion> lista = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            String sql = "SELECT sensor_id, temperatura FROM mediciones";

            var stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                lista.add(new Medicion(
                        rs.getString("sensor_id"),
                        rs.getDouble("temperatura")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}
