package com.example.domain.model;

public class Medicion {

    private String sensorId;
    private double temperatura;

    public Medicion(String sensorId, double temperatura) {
        this.sensorId = sensorId;
        this.temperatura = temperatura;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public String getSensorId() {
        return sensorId;
    }
}
