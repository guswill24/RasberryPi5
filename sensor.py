import os
os.environ["BLINKA_FORCEBOARD"] = "RASPBERRY_PI_4B"

import time
import json
import board
import adafruit_dht
import paho.mqtt.publish as publish
import paho.mqtt.client as mqtt
import sys
import RPi.GPIO as GPIO

# ==============================
# 🔧 CONFIGURACIÓN
# ==============================

SENSOR_ID = "sensor-2"  # 🔥 CAMBIAR EN CADA RASPBERRY
BROKER_IP = "192.168.0.150"

TOPIC_DATA = "sensores/medicion"
TOPIC_CMD = f"sensores/comando/{SENSOR_ID}"

BUZZER_PIN = 17
TEMP_ALERTA = 29

# ==============================
# 🔌 GPIO BUZZER
# ==============================

GPIO.setmode(GPIO.BCM)
GPIO.setup(BUZZER_PIN, GPIO.OUT)
GPIO.output(BUZZER_PIN, GPIO.LOW)

# ==============================
# 🌡️ SENSOR DHT11
# ==============================

dht = adafruit_dht.DHT11(board.D4)

print(f"🚀 Iniciando {SENSOR_ID}...")

# ==============================
# 🔊 CONTROL BUZZER
# ==============================

def buzzer_on():
    GPIO.output(BUZZER_PIN, GPIO.HIGH)

def buzzer_off():
    GPIO.output(BUZZER_PIN, GPIO.LOW)

def beep():
    try:
        print("🔊 Beep")
        buzzer_on()
        time.sleep(1)
        buzzer_off()
    except Exception as e:
        print("Error buzzer:", e)

# ==============================
# 📥 MQTT COMANDOS (SUBSCRIBER)
# ==============================

def on_connect(client, userdata, flags, rc):
    print("📡 Conectado a broker (listener)")
    client.subscribe(TOPIC_CMD)

def on_message(client, userdata, msg):
    comando = msg.payload.decode()
    print("📥 Comando recibido:", comando)

    if comando == "ON":
        buzzer_on()

    elif comando == "OFF":
        buzzer_off()

    elif comando == "BEEP":
        beep()

def iniciar_listener():
    client = mqtt.Client()
    client.on_connect = on_connect
    client.on_message = on_message

    client.connect(BROKER_IP, 1883, 60)
    client.loop_start()

# ==============================
# 📡 ENVÍO MQTT
# ==============================

def enviar_mqtt(payload):
    try:
        publish.single(
            topic=TOPIC_DATA,
            payload=json.dumps(payload),
            hostname=BROKER_IP,
        )
        return True
    except Exception as e:
        print("❌ Error MQTT:", e)
        return False

# ==============================
# 🚀 INICIAR LISTENER
# ==============================

iniciar_listener()

# ==============================
# 🔁 LOOP PRINCIPAL
# ==============================

try:
    while True:
        try:
            temperatura = dht.temperature
            humedad = dht.humidity

            if temperatura is not None and humedad is not None:

                medicion = {
                    "sensorId": SENSOR_ID,
                    "temperatura": round(temperatura, 2),
                    "humedad": round(humedad, 2),
                    "timestamp": int(time.time())
                }

                print("📤 Enviando:", medicion)

                # 🔥 ENVÍO MQTT
                if not enviar_mqtt(medicion):
                    print("Reintentando...")
                    time.sleep(2)
                    enviar_mqtt(medicion)

                # 🔔 ALERTA LOCAL (OPCIONAL)
                if temperatura >= TEMP_ALERTA:
                    print("⚠️ Alerta local")
                    beep()

            else:
                print("⚠️ Lectura inválida")

        except RuntimeError as e:
            print("⚠️ Error lectura:", e)

        time.sleep(5)

# ==============================
# 🛑 CTRL + C
# ==============================

except KeyboardInterrupt:
    print("\n⛔ Interrupción detectada")

# ==============================
# ❌ ERROR CRÍTICO
# ==============================

except Exception as e:
    print("❌ Error crítico:", e)

# ==============================
# 🧹 LIMPIEZ
# ==============================

finally:
    print("🧹 Liberando recursos..." )

    try:
        dht.exit()
    except Exception:
        pass

    buzzer_off()
    GPIO.cleanup()

    print("✅ Sistema detenido correctamente")
    sys.exit(0)
