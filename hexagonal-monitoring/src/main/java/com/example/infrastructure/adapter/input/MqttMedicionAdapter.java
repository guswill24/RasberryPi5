package com.example.infrastructure.adapter.input;

import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;
import com.example.application.port.input.RegistrarMedicionUseCase;
import com.example.domain.model.Medicion;
import org.eclipse.paho.client.mqttv3.*;
import org.json.JSONObject;

public class MqttMedicionAdapter {

    private final RegistrarMedicionUseCase useCase;
    private MqttClient client;

    public MqttMedicionAdapter(RegistrarMedicionUseCase useCase) {
        this.useCase = useCase;
    }

    public void start() {

        while (true) {
            try {
                System.out.println("Conectando a MQTT...");

                client = new MqttClient(
                        "tcp://localhost:1883",
                        "backend-main",
                        new MemoryPersistence()
                );

                MqttConnectOptions options = new MqttConnectOptions();
                options.setCleanSession(true);
                options.setAutomaticReconnect(true);

                client.connect(options);

                System.out.println("✅ Conectado a MQTT");

                client.setCallback(new MqttCallback() {

                    @Override
                    public void connectionLost(Throwable cause) {
                        System.out.println("❌ Conexión perdida");
                        cause.printStackTrace();
                    }

                    @Override
                    public void messageArrived(String topic, MqttMessage message) {

                        String payload = new String(message.getPayload());
                        System.out.println("📩 Mensaje recibido: " + payload);

                        try {
                            JSONObject json = new JSONObject(payload);

                            String sensorId = json.getString("sensorId");
                            double temperatura = json.getDouble("temperatura");

                            Medicion m = new Medicion(sensorId, temperatura);

                            // 🔥 Ejecutar caso de uso
                            useCase.ejecutar(m);

                            // 🔥 LÓGICA CENTRALIZADA DE ALERTA
                            if (temperatura >= 30) {
                                enviarComando(sensorId, "ON");
                            } else {
                                enviarComando(sensorId, "OFF");
                            }

                        } catch (Exception e) {
                            System.out.println("❌ Error procesando mensaje");
                            e.printStackTrace();
                        }
                    }

                    @Override
                    public void deliveryComplete(IMqttDeliveryToken token) {}
                });

                client.subscribe("sensores/medicion", 1);

                System.out.println("📡 Suscrito a sensores/medicion");

                break;

            } catch (Exception e) {
                System.out.println("❌ Error conectando MQTT, reintentando...");
                e.printStackTrace();

                try {
                    Thread.sleep(3000);
                } catch (InterruptedException ignored) {}
            }
        }
    }

    // ==============================
    // 🔥 PUBLICAR COMANDO A SENSOR
    // ==============================

    private void enviarComando(String sensorId, String comando) {
        try {
            String topic = "sensores/comando/" + sensorId;

            MqttMessage msg = new MqttMessage(comando.getBytes());
            msg.setQos(1);

            client.publish(topic, msg);

            System.out.println("🚨 Comando enviado → " + sensorId + ": " + comando);

        } catch (Exception e) {
            System.out.println("❌ Error enviando comando MQTT");
            e.printStackTrace();
        }
    }
}
